package com.helpdesk.ticket.domain.vo;

import com.helpdesk.ticket.domain.exceptions.TicketDomainException;

public record TicketDescription(String description) {

    public TicketDescription {
        if (description == null || description.isBlank()) {
            throw new TicketDomainException("Description must not be empty");
        }

        if (description.length() < 20) {
            throw new TicketDomainException("Description must be at least 20 characters long");
        }
    }
}