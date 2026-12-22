package com.helpdesk.ticket.application;

import com.helpdesk.ticket.application.dto.CreateTicketInput;
import com.helpdesk.ticket.application.dto.TicketOutput;
import com.helpdesk.ticket.domain.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateTicketUseCase {

    private final TicketRepository ticketRepository;

    public TicketOutput execute(CreateTicketInput input) {
        var ticket = input.toDomain();
        var saved = ticketRepository.save(ticket);
        return TicketOutput.from(saved);
    }
}
