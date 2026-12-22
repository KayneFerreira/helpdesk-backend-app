package com.helpdesk.ticket.infrastructure.http.response;

import com.helpdesk.ticket.application.dto.TicketOutput;

public record TicketResponse(String id,
                             String title,
                             String description,
                             String status,
                             String createdAt,
                             String updatedAt
                             ) {
    public static TicketResponse from(TicketOutput output) {
        return new TicketResponse(
                output.id(),
                output.title(),
                output.description(),
                output.status(),
                output.createdAt(),
                output.updatedAt()
        );
    }
}
