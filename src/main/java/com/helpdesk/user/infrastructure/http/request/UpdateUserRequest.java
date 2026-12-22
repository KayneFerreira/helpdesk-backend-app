package com.helpdesk.user.infrastructure.http.request;

import com.helpdesk.user.application.dto.UpdateUserInput;

public record UpdateUserRequest(String name,
                                String email,
                                String password,
                                String role) {

    public UpdateUserInput toInput() {
        return new UpdateUserInput(name, email, password, role);
    }
}
