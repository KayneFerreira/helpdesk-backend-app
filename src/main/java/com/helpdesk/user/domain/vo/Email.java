package com.helpdesk.user.domain.vo;

import com.helpdesk.user.domain.exceptions.UserDomainException;

public record Email(String email) {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public Email {
        if (email == null || email.isBlank()) {
            throw new UserDomainException("Email must not be empty");
        }

        if (!email.matches(EMAIL_REGEX)) {
            throw new UserDomainException("Must be a valid email");
        }
    }
}
