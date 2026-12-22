package com.helpdesk.ticket.domain.exceptions;

public class TicketDomainException extends RuntimeException {
    public TicketDomainException(String msg) {
        super(msg);
    }
}
