package com.metro.ticketsystem.service;

import com.metro.ticketsystem.config.StationConfig;
import com.metro.ticketsystem.dto.TicketRequest;
import com.metro.ticketsystem.model.Ticket;
import com.metro.ticketsystem.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository repo;
    private final StationConfig stationConfig;

    public Ticket createTicket(TicketRequest req) {
        Ticket t = new Ticket();

        t.setTicketId(UUID.randomUUID().toString());
        t.setSource(req.getSource());
        t.setDestination(req.getDestination());

        t.setPrice(stationConfig.getPrice(req.getSource(), req.getDestination()));

        t.setCreatedAt(LocalDateTime.now());
        t.setExpiryTime(LocalDateTime.now().plusHours(18));

        t.setUsageCount(0);
        t.setEntered(false);

        return repo.save(t);
    }

    public String enter(String id) {
        Ticket t = repo.findById(id).orElseThrow();

        if (LocalDateTime.now().isAfter(t.getExpiryTime()))
            return "Ticket Expired";

        if (t.isEntered())
            return "Already Entered";

        t.setEntered(true);
        t.setUsageCount(1);

        repo.save(t);
        return "Entry Success";
    }

    public String exit(String id) {
        Ticket t = repo.findById(id).orElseThrow();

        if (!t.isEntered())
            return "Entry not done";

        if (t.getUsageCount() >= 2)
            return "Already used";

        t.setUsageCount(2);

        repo.save(t);
        return "Exit Success";
    }
}