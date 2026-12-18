package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.CreateEventRequest;
import com.vizsga.lumi.dto.response.EventResponse;
import com.vizsga.lumi.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EventController {

    private final EventService eventService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody CreateEventRequest request) {
        return eventService.createEvent(request);
    }

    @GetMapping
    public List<EventResponse> getAll() {
        return eventService.getAll();
    }

    @GetMapping("/{id}")
    public EventResponse getById(@PathVariable Integer id) {
        return eventService.getById(id);
    }

    @GetMapping("/category/{category}")
    public List<EventResponse> getByCategory(@PathVariable String category) {
        return eventService.getByCategory(category);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        eventService.softDelete(id);
    }
}