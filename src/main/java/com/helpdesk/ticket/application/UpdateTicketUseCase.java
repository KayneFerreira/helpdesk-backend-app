package com.helpdesk.ticket.application;

import com.helpdesk.ticket.application.dto.TicketOutput;
import com.helpdesk.ticket.application.dto.UpdateTicketInput;
import com.helpdesk.ticket.domain.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateTicketUseCase {

    private final TicketRepository repository;

    public TicketOutput execute(UpdateTicketInput input, String id) {
        var ticket = input.toDomain();
        var output = repository.update(ticket, id);
        return TicketOutput.from(output);
    }
}
