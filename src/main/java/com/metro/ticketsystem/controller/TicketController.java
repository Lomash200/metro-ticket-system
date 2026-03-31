package com.metro.ticketsystem.controller;

import com.metro.ticketsystem.dto.TicketRequest;
import com.metro.ticketsystem.model.Ticket;
import com.metro.ticketsystem.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@CrossOrigin("*")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService service;

    @PostMapping("/ticket")
    public Ticket create(@RequestBody TicketRequest req) {
        return service.createTicket(req);
    }

    @PostMapping("/enter/{id}")
    public String enter(@PathVariable String id) {
        return service.enter(id);
    }

    @PostMapping("/exit/{id}")
    public String exit(@PathVariable String id) {
        return service.exit(id);
    }
}