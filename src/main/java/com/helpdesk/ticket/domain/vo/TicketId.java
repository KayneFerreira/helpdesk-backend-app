package com.helpdesk.ticket.domain.vo;

import java.util.UUID;

public record TicketId(UUID id) {
    public TicketId() {
        this(UUID.randomUUID());
    }
}
