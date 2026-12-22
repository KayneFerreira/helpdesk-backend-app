package com.helpdesk.ticket.domain;

import com.helpdesk.ticket.domain.vo.TicketDescription;
import com.helpdesk.ticket.domain.vo.TicketId;
import com.helpdesk.ticket.domain.vo.TicketTitle;
import lombok.Getter;

import java.time.Instant;

@Getter
public class Ticket {

    private TicketId id;
    private TicketTitle title;
    private TicketDescription description;
    private TicketStatus status;

    //private UUID customerId;
    //private UUID assignedAgentId;

    private Instant createdAt;
    private Instant updatedAt;

    private Ticket(TicketId id, TicketTitle title, TicketDescription description, TicketStatus status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    private Ticket(TicketId id, TicketTitle title, TicketDescription description, TicketStatus status,
                   Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Ticket create(TicketTitle title, TicketDescription description, TicketStatus status) {
        return new Ticket(new TicketId(), title, description, status);
    }

    public static Ticket restore(TicketId id, TicketTitle title, TicketDescription description, TicketStatus status,
                                 Instant createdAt, Instant updatedAt) {
        return new Ticket(id, title, description, status, createdAt, updatedAt);
    }
}
