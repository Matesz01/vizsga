package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.CreateEventCategoriesRequest;
import com.vizsga.lumi.dto.request.CreateEventRequest;
import com.vizsga.lumi.dto.response.EventCategoryResponse;
import com.vizsga.lumi.dto.response.EventResponse;
import com.vizsga.lumi.service.EventCategoryService;
import com.vizsga.lumi.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EventController {

    private final EventCategoryService eventCategoryService;
    private final EventService eventService;


    @PostMapping("/category")
    @ResponseStatus(HttpStatus.CREATED)
    public EventCategoryResponse create(@Valid @RequestBody CreateEventCategoriesRequest request) {
        return eventCategoryService.createEvent(request);
    }
    @PostMapping("/event")
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody CreateEventRequest request) {
        return eventService.createEvent(request);
    }
}
