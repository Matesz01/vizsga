package com.vizsga.lumi.service;


import com.vizsga.lumi.dto.request.CreateEventRequest;
import com.vizsga.lumi.dto.response.EventResponse;
import com.vizsga.lumi.model.Event;
import com.vizsga.lumi.model.EventCategories;
import com.vizsga.lumi.repository.EventCategoryRepository;
import com.vizsga.lumi.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventCategoryRepository eventCategoryRepository;
    private final EventRepository eventRepository;

    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        EventCategories category = eventCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen kategória: " + request.getCategoryId()));

        if (request.getDateEnd() != null && request.getDateEnd().isBefore(request.getDateStart())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A befejezés nem lehet a kezdés előtt");
        }

        Event event = Event.builder()
                .category(category)
                .title(request.getTitle())
                .subtitle(request.getSubtitle())
                .location(request.getLocation())
                .description(request.getDescription())
                .dateStart(request.getDateStart())
                .dateEnd(request.getDateEnd())
                .imgUrl(request.getImgUrl())
                .isFeatured(Boolean.TRUE.equals(request.getIsFeatured()))
                .build();

        Event saved = eventRepository.save(event);
        return toResponseDto(saved);
    }
    private EventResponse toResponseDto(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .categoryId(event.getCategory().getId())
                .categoryName(event.getCategory().getName())
                .title(event.getTitle())
                .subtitle(event.getSubtitle())
                .location(event.getLocation())
                .description(event.getDescription())
                .dateStart(event.getDateStart())
                .dateEnd(event.getDateEnd())
                .imgUrl(event.getImgUrl())
                .isFeatured(event.getIsFeatured())
                .build();
    }
}
