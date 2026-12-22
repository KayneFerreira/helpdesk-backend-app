package com.helpdesk.user.infrastructure.http.response;

import com.helpdesk.user.application.dto.UserOutput;

public record UserResponse(String id,
                           String name,
                           String email,
                           String role,
                           String createdAt,
                           String updatedAt) {

    public static UserResponse from(UserOutput output) {
        return new UserResponse(
                output.id(),
                output.name(),
                output.email(),
                output.role(),
                output.createdAt(),
                output.updatedAt());
    }
}
