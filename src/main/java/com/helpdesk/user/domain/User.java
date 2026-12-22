package com.helpdesk.user.domain;

import com.helpdesk.user.domain.vo.Email;
import com.helpdesk.user.domain.vo.Password;
import com.helpdesk.user.domain.vo.UserId;
import com.helpdesk.user.domain.vo.UserName;
import lombok.Getter;

import java.time.Instant;

@Getter
public class User {

    private UserId id;
    private UserName name;
    private Email email;
    private Password password;
    private UserRole role;
    private Instant createdAt;
    private Instant updatedAt;

    private User(UserId id, UserName name, Email email, Password password, UserRole role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    private User(UserId id, UserName name, Email email, Password password, UserRole role, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static User create(UserName name, Email email, Password password, UserRole role) {
        return new User(new UserId(), name, email, password, role);
    }

    public static User restore(UserId id, UserName name, Email email, Password password, UserRole role,
                               Instant createdAt, Instant updatedAt) {
        return new User(id, name, email, password, role, createdAt, updatedAt);
    }
}
