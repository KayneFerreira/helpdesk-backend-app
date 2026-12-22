package com.helpdesk.user.domain.vo;

import com.helpdesk.user.domain.exceptions.UserDomainException;

public record Password(String password) {

    public Password {
        if (password == null || password.isBlank()) {
            throw new UserDomainException("Password must not be empty");
        }

        if (password.length() < 6) {
            throw new UserDomainException("Password must be at least 6 characters long");
        }
    }
}
