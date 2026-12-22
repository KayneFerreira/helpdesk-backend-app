package com.helpdesk.user.application.dto;

import com.helpdesk.user.domain.User;
import com.helpdesk.user.domain.UserRole;
import com.helpdesk.user.domain.vo.Email;
import com.helpdesk.user.domain.vo.Password;
import com.helpdesk.user.domain.vo.UserName;

public record CreateUserInput(String name,
                              String email,
                              String password,
                              String role) {

    public User toDomain() {
        return User.create(
                new UserName(name),
                new Email(email),
                new Password(password),
                UserRole.from(role)
                );
    }
}
