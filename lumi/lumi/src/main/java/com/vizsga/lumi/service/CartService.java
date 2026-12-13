package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.CreateCartRequest;
import com.vizsga.lumi.dto.response.CartResponse;
import com.vizsga.lumi.model.cart.Cart;
import com.vizsga.lumi.model.event.Event;
import com.vizsga.lumi.model.cart.TableSize;
import com.vizsga.lumi.model.user.User;
import com.vizsga.lumi.repository.cart.CartRepository;
import com.vizsga.lumi.repository.cart.CartStoredRepository;
import com.vizsga.lumi.repository.event.EventRepository;
import com.vizsga.lumi.repository.UserRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartService {

    private static final String RETRY_MESSAGE = "A tétel közben módosult, próbáld újra";

    private final CartRepository cartRepository;
    private final CartStoredRepository cartStoredRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final EventService eventService;
    private final EmailService emailService;
    private final EntityManager entityManager;

    @Transactional
    public CartResponse addToCart(CreateCartRequest request) {

        User user = userRepository.findByIdAndIsDeletedFalse(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó: " + request.getUserId()));
        if (Boolean.TRUE.equals(user.getIsBanned())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Ez a fiók le van tiltva.");
        }
        if (!Boolean.TRUE.equals(user.getEmailVerified())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "A fiókod még nincs aktiválva"
            );
        }

        Event event = eventRepository.findByIdAndIsDeletedFalse(request.getEventId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen esemény: " + request.getEventId()));
        assertEventNotStarted(event);
        assertAgeAllowed(user, event);

        if (cartRepository.existsByUser_IdAndEvent_IdAndIsDeletedFalse(user.getId(), event.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ez az esemény már a kosaradban van, a darabszámot ott módosíthatod");
        }

        TableSize size = request.getTableSize() == null ? TableSize.NONE : request.getTableSize();
        if (size != TableSize.NONE && !Boolean.TRUE.equals(event.getHasTable())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Ehhez az eseményhez nem foglalható asztal");
        }

        Cart cart = Cart.builder()
                .user(user)
                .event(event)
                .quantity(request.getQuantity() == null ? 1 : request.getQuantity())
                .tableSelected(size != TableSize.NONE)
                .tableSize(size)
                .isReserved(false)
                .isDeleted(false)
                .build();

        return toResponseDto(cartRepository.save(cart));
    }

    @Transactional(readOnly = true)
    public List<CartResponse> getAll() {
        return cartRepository.findAllByIsDeletedFalse().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public CartResponse getById(Integer id) {
        return toResponseDto(findActiveCart(id));
    }

    @Transactional(readOnly = true)
    public List<CartResponse> getByUser(Integer userId, Boolean reserved) {
        userRepository.findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó: " + userId));

        List<Cart> items = (reserved == null)
                ? cartRepository.findAllByUser_IdAndIsDeletedFalse(userId)
                : cartRepository.findAllByUser_IdAndIsReservedAndIsDeletedFalse(userId, reserved);

        return items.stream().map(this::toResponseDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CartResponse> getByTableSize(String tableSize) {
        TableSize size;
        try {
            size = TableSize.valueOf(tableSize.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Ismeretlen asztalméret: " + tableSize + " (NONE, SMALL, MEDIUM, LARGE)");
        }
        return cartRepository.findAllByTableSizeAndIsDeletedFalse(size).stream()
                .map(this::toResponseDto)
                .toList();
    }

    //a tranzakció lezárása után megy a visszaigazoló email
    @Transactional
    public CartResponse reserve(Integer cartId) {
        Cart cart = findActiveCart(cartId);

        if (!Boolean.TRUE.equals(cart.getUser().getEmailVerified())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "A foglaláshoz előbb aktiválnod kell a fiókodat."
            );
        }

        if (Boolean.TRUE.equals(cart.getIsReserved())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ez a tétel már le van foglalva"
            );
        }
        assertEventNotStarted(cart.getEvent());
        assertAgeAllowed(cart.getUser(), cart.getEvent());

        Integer eventId = cart.getEvent().getId();
        int quantity = cart.getQuantity();

        if (cartStoredRepository.markReserved(cartId, quantity) == 0) {
            // lehet, hogy egy másik kérés közben már lefoglalta (pl. dupla kattintás)
            boolean nowReserved = cartRepository.findByIdAndIsDeletedFalse(cartId)
                    .map(c -> Boolean.TRUE.equals(c.getIsReserved()))
                    .orElse(false);
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    nowReserved ? "Ez a tétel már le van foglalva" : RETRY_MESSAGE);
        }
        // ha nincs elég hely, kivételt dob, és a tranzakció az előző lépést is visszavonja
        eventService.reserveSeats(eventId, quantity);

        Cart updated = findActiveCart(cartId);
        sendReservationEmailAfterCommit(updated);
        return toResponseDto(updated);
    }


    @Transactional
    public CartResponse cancelReservation(Integer cartId) {
        Cart cart = findActiveCart(cartId);
        if (!Boolean.TRUE.equals(cart.getIsReserved())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ez a tétel nincs lefoglalva");
        }

        Integer eventId = cart.getEvent().getId();
        int quantity = cart.getQuantity();

        if (cartStoredRepository.markUnreserved(cartId, quantity) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, RETRY_MESSAGE);
        }
        eventService.releaseSeats(eventId, quantity);

        return toResponseDto(findActiveCart(cartId));
    }



    @Transactional
    public CartResponse changeQuantity(Integer cartId, int newQuantity) {
        Cart cart = findActiveCart(cartId);
        int oldQuantity = cart.getQuantity();

        if (newQuantity == oldQuantity) {
            return toResponseDto(cart);
        }

        boolean reserved = Boolean.TRUE.equals(cart.getIsReserved());
        Integer eventId = cart.getEvent().getId();
        int delta = newQuantity - oldQuantity;

        if (reserved && delta > 0) {
            assertEventNotStarted(cart.getEvent());
        }

        if (cartStoredRepository.updateQuantity(
                cartId, oldQuantity, newQuantity, reserved
        ) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, RETRY_MESSAGE);
        }

        if (reserved) {
            if (delta > 0) {
                eventService.reserveSeats(eventId, delta);
            } else {
                eventService.releaseSeats(eventId, -delta);
            }
        }

        entityManager.refresh(cart);

        return toResponseDto(cart);
    }


    @Transactional
    public void softDelete(Integer cartId) {
        Cart cart = findActiveCart(cartId);
        boolean reserved = Boolean.TRUE.equals(cart.getIsReserved());
        Integer eventId = cart.getEvent().getId();
        int quantity = cart.getQuantity();

        if (cartStoredRepository.markDeleted(cartId, quantity, reserved, LocalDateTime.now()) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, RETRY_MESSAGE);
        }
        if (reserved) {
            eventService.releaseSeats(eventId, quantity);
        }
    }

    private Cart findActiveCart(Integer id) {
        return cartRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen kosártétel: " + id));
    }

    private void assertEventNotStarted(Event event) {
        if (!event.getStartTime().isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Az esemény már elkezdődött");
        }
    }


    private void assertAgeAllowed(User user, Event event) {
        if (user.getBornDate().isAfter(event.getAge())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Nem felelsz meg az esemény minimum életkori követelményének");
        }
    }


    private boolean isAdultAtEvent(User user, Event event) {
        LocalDate eventDay = event.getStartTime().toLocalDate();
        return !user.getBornDate().toLocalDate().plusYears(18).isAfter(eventDay);
    }


    private void sendReservationEmailAfterCommit(Cart cart) {
        User user = cart.getUser();
        Event event = cart.getEvent();

        EmailService.ReservationDetails details = new EmailService.ReservationDetails(
                cart.getId(),
                user.getEmail(),
                user.getFirstName(),
                event.getName(),
                event.getStartTime(),
                event.getLocation(),
                cart.getQuantity(),
                event.getPrice() * cart.getQuantity(),
                cart.getTableSize(),
                isAdultAtEvent(user, event));

        Runnable send = () -> {
            try {
                emailService.sendReservationEmail(details);
            } catch (Exception e) {
                log.warn("A foglalási email küldése nem sikerült (kosártétel: {}): {}",
                        details.reservationId(), e.getMessage());
            }
        };

        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    send.run();
                }
            });
        } else {
            send.run();
        }
    }

    private CartResponse toResponseDto(Cart cart) {
        Event e = cart.getEvent();
        return CartResponse.builder()
                .id(cart.getId())
                .userId(cart.getUser().getId())
                .eventId(e.getId())
                .eventName(e.getName())
                .eventStartTime(e.getStartTime())
                .eventPrice(e.getPrice())
                .eventImgUrl(e.getImgUrl())
                .quantity(cart.getQuantity())
                .totalPrice(e.getPrice() * cart.getQuantity())
                .tableSelected(cart.getTableSelected())
                .tableSize(cart.getTableSize())
                .reserved(cart.getIsReserved())
                .build();
    }
}