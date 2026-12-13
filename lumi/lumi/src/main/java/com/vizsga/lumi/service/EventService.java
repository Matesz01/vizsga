package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.CreateEventRequest;
import com.vizsga.lumi.dto.response.EventResponse;
import com.vizsga.lumi.model.event.Event;
import com.vizsga.lumi.repository.event.EventRepository;
import com.vizsga.lumi.repository.event.EventStoredRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventStoredRepository eventStoredRepository;

    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A befejezésnek a kezdés után kell lennie");
        }

        Event event = Event.builder()
                .name(request.getName())
                .description(request.getDescription())
                .eventDate(request.getEventDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .location(request.getLocation())
                .category(request.getCategory())
                .price(request.getPrice())
                .hasTable(Boolean.TRUE.equals(request.getHasTable()))
                .maxCapacity(request.getMaxCapacity())
                .capacityLeft(request.getMaxCapacity())   // induláskor minden hely szabad
                .imgUrl(request.getImgUrl() == null || request.getImgUrl().isBlank()
                        ? "default-event.png" : request.getImgUrl())
                .age(request.getAge())
                .gender(request.getGender())
                .extra(request.getExtra() == null ? "" : request.getExtra())
                .isDeleted(false)
                .build();

        return toResponseDto(eventRepository.save(event));
    }

    @Transactional(readOnly = true)
    public List<EventResponse> getAll() {
        return eventRepository.findAllByIsDeletedFalse().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public EventResponse getById(Integer id) {
        return toResponseDto(findActiveEvent(id));
    }

    @Transactional(readOnly = true)
    public List<EventResponse> getByCategory(String category) {
        List<EventResponse> events = eventRepository
                .findAllByCategory(category.trim())
                .stream()
                .map(this::toResponseDto)
                .toList();

        if (events.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Nincs esemény ebben a kategóriában: " + category);
        }
        return events;
    }

    @Transactional
    public void softDelete(Integer id) {
        Event event = findActiveEvent(id);
        event.setIsDeleted(true);
        event.setDeletedAt(LocalDateTime.now());
    }



    @Transactional
    public void reserveSeats(Integer eventId, int count) {
        if (count <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

        int affectedRows = eventStoredRepository.decreaseCapacity(eventId, count);

        if (affectedRows == 0) {
            eventRepository.findByIdAndIsDeletedFalse(eventId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Nincs ilyen aktív esemény"
                    ));

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Nincs elég szabad hely az eseményen"
            );
        }
    }
    @Transactional
    public void releaseSeats(Integer eventId, int count) {
        eventStoredRepository.increaseCapacity(eventId, count);
    }

    private Event findActiveEvent(Integer id) {
        return eventRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen esemény: " + id));
    }

    private EventResponse toResponseDto(Event e) {
        return EventResponse.builder()
                .id(e.getId())
                .name(e.getName())
                .description(e.getDescription())
                .eventDate(e.getEventDate())
                .startTime(e.getStartTime())
                .endTime(e.getEndTime())
                .location(e.getLocation())
                .category(e.getCategory())
                .price(e.getPrice())
                .hasTable(e.getHasTable())
                .maxCapacity(e.getMaxCapacity())
                .capacityLeft(e.getCapacityLeft())
                .imgUrl(e.getImgUrl())
                .age(e.getAge())
                .gender(e.getGender())
                .extra(e.getExtra())
                .build();
    }
}