package com.helpdesk.ticket.infrastructure.http.request;

import com.helpdesk.ticket.application.dto.CreateTicketInput;

public record CreateTicketRequest (String title,
                                   String description,
                                   String status) {

    public CreateTicketInput toInput() {
        return new CreateTicketInput(title, description, status);
    }
}