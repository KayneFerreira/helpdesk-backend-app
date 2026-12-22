package com.helpdesk.user.infrastructure.http.request;

import com.helpdesk.user.application.dto.CreateUserInput;

public record CreateUserRequest(String name,
                                String email,
                                String password,
                                String role) {

    public CreateUserInput toInput() {
        return new CreateUserInput(name, email, password, role);
    }
}
