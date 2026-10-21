package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.CreateTicketTypeRequest;
import com.vizsga.lumi.dto.response.TicketTypeResponse;
import com.vizsga.lumi.service.TicketTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-types")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TicketTypeController {

    private final TicketTypeService ticketTypeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketTypeResponse create(@Valid @RequestBody CreateTicketTypeRequest request) {
        return ticketTypeService.createTicketType(request);
    }

    @GetMapping
    public List<TicketTypeResponse> getAll() {
        return ticketTypeService.getAllTicketType();
    }

    @GetMapping("/{id}")
    public TicketTypeResponse getById(@PathVariable Integer id) {
        return ticketTypeService.getTicketTypeById(id);
    }

    @GetMapping("/event/{eventId}")
    public List<TicketTypeResponse> getByEvent(@PathVariable Integer eventId) {
        return ticketTypeService.getTicketTypeByEventId(eventId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        ticketTypeService.softDeleteTicketTypeById(id);
    }
}