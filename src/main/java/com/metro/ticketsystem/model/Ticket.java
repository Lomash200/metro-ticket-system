package com.metro.ticketsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Ticket {

    @Id
    private String ticketId;

    private String source;
    private String destination;
    private int price;

    private LocalDateTime createdAt;
    private LocalDateTime expiryTime;

    private int usageCount;
    private boolean entered;
}