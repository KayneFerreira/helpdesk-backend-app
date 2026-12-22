package com.helpdesk.ticket.application.dto;

import com.helpdesk.ticket.domain.Ticket;

public record TicketOutput(String id,
                           String title,
                           String description,
                           String status,
                           String createdAt,
                           String updatedAt) {

    public static TicketOutput from(Ticket ticket) {
        return new TicketOutput(
                ticket.getId().id().toString(),
                ticket.getTitle().title(),
                ticket.getDescription().description(),
                ticket.getStatus().toString(),
                ticket.getCreatedAt().toString(),
                ticket.getUpdatedAt().toString()
        );
    }
}
