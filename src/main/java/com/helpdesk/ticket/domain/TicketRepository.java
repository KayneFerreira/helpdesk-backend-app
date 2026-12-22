package com.helpdesk.ticket.domain;

import java.util.List;

public interface TicketRepository {
    Ticket save(Ticket ticket);
    List<Ticket> findAll();
    Ticket findById(String id);
    Ticket update(Ticket ticket, String id);
    void deleteById(String id);
}
