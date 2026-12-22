package com.helpdesk.ticket.application.dto;

import com.helpdesk.ticket.domain.Ticket;
import com.helpdesk.ticket.domain.TicketStatus;
import com.helpdesk.ticket.domain.vo.TicketDescription;
import com.helpdesk.ticket.domain.vo.TicketTitle;

public record UpdateTicketInput(String title,
                                String description,
                                String status) {

    public Ticket toDomain() {
        return Ticket.create(
                new TicketTitle(title),
                new TicketDescription(description),
                TicketStatus.from(status)
        );
    }
}
