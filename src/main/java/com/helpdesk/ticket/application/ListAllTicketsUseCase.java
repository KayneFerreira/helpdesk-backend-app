package com.helpdesk.ticket.application;

import com.helpdesk.ticket.application.dto.TicketOutput;
import com.helpdesk.ticket.domain.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListAllTicketsUseCase {

    private final TicketRepository ticketRepository;

    public List<TicketOutput> execute() {
        return ticketRepository.findAll()
                .stream()
                .map(TicketOutput::from)
                .toList();
    }
}
