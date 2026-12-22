package com.helpdesk.user.domain.vo;

import com.helpdesk.user.domain.exceptions.UserDomainException;

public record UserName(String name) {

    public UserName {
        if (name == null || name.isBlank()) {
            throw new UserDomainException("Name must not be empty");
        }

        if (name.length() < 4) {
            throw new UserDomainException("Name must be at least 4 characters long");
        }
    }
}
