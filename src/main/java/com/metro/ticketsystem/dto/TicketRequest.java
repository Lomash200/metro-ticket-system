package com.metro.ticketsystem.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private String source;
    private String destination;
}