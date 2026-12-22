package com.helpdesk.user.domain;

import com.helpdesk.user.domain.exceptions.UserDomainException;

import java.util.Arrays;

public enum UserRole {
    ADMIN,
    AGENT,
    CUSTOMER;

    public static UserRole from(String value) {
        return Arrays.stream(values())
                .filter(role -> role.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new UserDomainException("Invalid role: " + value));
    }
}
