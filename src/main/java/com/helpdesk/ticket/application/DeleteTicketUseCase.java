package com.helpdesk.ticket.application;

import com.helpdesk.ticket.domain.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteTicketUseCase {

    private final TicketRepository ticketRepository;

    public void execute(String id) {
        ticketRepository.deleteById(id);
    }
}
