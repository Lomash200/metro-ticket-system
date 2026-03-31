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

    // Create Ticket
    public Ticket createTicket(TicketRequest req) {

        // Normalize input (case-insensitive)
        String source = req.getSource().toUpperCase();
        String destination = req.getDestination().toUpperCase();

        // Validate station names
        if (!stationConfig.contains(source) || !stationConfig.contains(destination)) {
            throw new RuntimeException("Invalid station name");
        }

        Ticket t = new Ticket();

        // Generate unique ticket ID
        t.setTicketId(UUID.randomUUID().toString());

        // Set journey details
        t.setSource(source);
        t.setDestination(destination);

        // Calculate price using stations.json
        t.setPrice(stationConfig.getPrice(source, destination));

        // Set timestamps
        t.setCreatedAt(LocalDateTime.now());
        t.setExpiryTime(LocalDateTime.now().plusHours(18));

        // Initialize state
        t.setUsageCount(0);
        t.setEntered(false);

        return repo.save(t);
    }

    // Entry validation
    public String enter(String id) {
        Ticket t = repo.findById(id).orElseThrow();

        // Check expiry
        if (LocalDateTime.now().isAfter(t.getExpiryTime()))
            return "Ticket Expired";

        // Prevent duplicate entry
        if (t.isEntered())
            return "Already Entered";

        t.setEntered(true);
        t.setUsageCount(1);

        repo.save(t);
        return "Entry Success";
    }

    // Exit validation
    public String exit(String id) {
        Ticket t = repo.findById(id).orElseThrow();

        // Check expiry
        if (LocalDateTime.now().isAfter(t.getExpiryTime()))
            return "Ticket Expired";

        // Ensure entry happened before exit
        if (!t.isEntered())
            return "Entry not done";

        // Prevent multiple usage
        if (t.getUsageCount() >= 2)
            return "Already used";

        t.setUsageCount(2);

        repo.save(t);
        return "Exit Success";
    }
}