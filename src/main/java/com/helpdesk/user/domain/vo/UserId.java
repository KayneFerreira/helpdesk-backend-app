package com.helpdesk.user.domain.vo;

import java.util.UUID;

public record UserId(UUID id) {

    public UserId() {
        this(UUID.randomUUID());
    }
}
