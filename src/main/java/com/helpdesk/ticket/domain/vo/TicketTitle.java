package com.helpdesk.ticket.domain.vo;

import com.helpdesk.ticket.domain.exceptions.TicketDomainException;

public record TicketTitle(String title) {

    public TicketTitle {
        if (title == null || title.isBlank()) {
            throw new TicketDomainException("Title must not be empty");
        }

        if (title.length() < 10) {
            throw new TicketDomainException("Title must be at least 10 characters long");
        }
    }
}