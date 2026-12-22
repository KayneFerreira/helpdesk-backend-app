package com.helpdesk.user.application.dto;

import com.helpdesk.user.domain.User;

public record UserOutput(String id,
                         String name,
                         String email,
                         String role,
                         String createdAt,
                         String updatedAt) {

    public static UserOutput from(User saved) {
        return new UserOutput(
                saved.getId().id().toString(),
                saved.getName().name(),
                saved.getEmail().email(),
                saved.getRole().toString(),
                saved.getCreatedAt().toString(),
                saved.getUpdatedAt().toString()
        );
    }
}
