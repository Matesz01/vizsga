package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.CreateTicketTypeRequest;
import com.vizsga.lumi.dto.response.TicketTypeResponse;
import com.vizsga.lumi.model.Event;
import com.vizsga.lumi.model.TicketType;
import com.vizsga.lumi.repository.EventRepository;
import com.vizsga.lumi.repository.TicketTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketTypeService {

    private final TicketTypeRepository ticketTypeRepository;
    private final EventRepository eventRepository;

    @Transactional
    public TicketTypeResponse createTicketType(CreateTicketTypeRequest request) {
        Event event = findActiveEvent(request.getEventId());

        TicketType ticketType = TicketType.builder()
                .event(event)
                .type(request.getType())
                .price(request.getPrice())
                .stock(request.getStock())
                .build();

        return toResponseDto(ticketTypeRepository.save(ticketType));
    }

    @Transactional(readOnly = true)
    public List<TicketTypeResponse> getAllTicketType() {
        return ticketTypeRepository.findAllByIsDeletedFalse().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public TicketTypeResponse getTicketTypeById(Integer id) {
        return toResponseDto(findActiveTicketType(id));
    }

    @Transactional(readOnly = true)
    public List<TicketTypeResponse> getTicketTypeByEventId(Integer eventId) {
        findActiveEvent(eventId);
        return ticketTypeRepository.findAllByEvent_IdAndIsDeletedFalse(eventId).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional
    public void softDeleteTicketTypeById(Integer id) {
        TicketType ticketType = findActiveTicketType(id);
        ticketType.setIsDeleted(true);
        ticketType.setDeletedAt(LocalDateTime.now());
    }

    private Event findActiveEvent(Integer eventId) {
        return eventRepository.findByIdAndIsDeletedFalse(eventId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen esemény: " + eventId));
    }

    private TicketType findActiveTicketType(Integer id) {
        return ticketTypeRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen jegytípus: " + id));
    }

    private TicketTypeResponse toResponseDto(TicketType ticketType) {
        return TicketTypeResponse.builder()
                .id(ticketType.getId())
                .eventId(ticketType.getEvent().getId())
                .eventTitle(ticketType.getEvent().getTitle())
                .type(ticketType.getType())
                .price(ticketType.getPrice())
                .stock(ticketType.getStock())
                .reserved(ticketType.getReserved())
                .build();
    }
}