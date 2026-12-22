package com.helpdesk.ticket.domain;

import com.helpdesk.user.domain.exceptions.UserDomainException;

import java.util.Arrays;

public enum TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED;

    public static TicketStatus from(String value) {
        return Arrays.stream(values())
                .filter(role -> role.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new UserDomainException("Invalid ticket status: " + value));
    }
}
