package com.helpdesk.ticket.application;

import com.helpdesk.ticket.application.dto.TicketOutput;
import com.helpdesk.ticket.domain.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindTicketByIdUseCase {

    private final TicketRepository repository;

    public TicketOutput execute(String id) {
        return TicketOutput.from(repository.findById(id));
    }
}
