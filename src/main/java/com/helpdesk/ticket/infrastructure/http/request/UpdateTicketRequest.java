package com.helpdesk.ticket.infrastructure.http.request;

import com.helpdesk.ticket.application.dto.UpdateTicketInput;

public record UpdateTicketRequest(String title,
                                  String description,
                                  String status) {

    public UpdateTicketInput toInput() {
        return new UpdateTicketInput(title, description, status);
    }
}