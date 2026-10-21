package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.CreateEventCategoriesRequest;
import com.vizsga.lumi.dto.response.EventCategoryResponse;
import com.vizsga.lumi.model.EventCategories;
import com.vizsga.lumi.repository.EventCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class EventCategoryService {

    private final EventCategoryRepository eventCategoryRepository;

    @Transactional
    public EventCategoryResponse createEvent(CreateEventCategoriesRequest request) {

        if (eventCategoryRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ez a kategória név már foglalt: " + request.getName());
        }
        EventCategories categories = EventCategories.builder()
                .name(request.getName())
                .isDeleted(false)
                .build();
        EventCategories saved = eventCategoryRepository.save(categories);
        return EventCategoryResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .build();
    }

}