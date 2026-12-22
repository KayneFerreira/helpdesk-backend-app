package com.helpdesk.user.infrastructure.persistence.mapper;

import com.helpdesk.user.domain.User;
import com.helpdesk.user.domain.vo.Email;
import com.helpdesk.user.domain.vo.Password;
import com.helpdesk.user.domain.vo.UserId;
import com.helpdesk.user.domain.vo.UserName;
import com.helpdesk.user.infrastructure.persistence.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserEntityMapper {

    public UserEntity toEntity(User domain) {
        if (domain == null) return null;

        UserEntity entity = new UserEntity();
        entity.setId(domain.getId().id());
        entity.setName(domain.getName().name());
        entity.setPassword(domain.getPassword().password());
        entity.setEmail(domain.getEmail().email());
        entity.setRole(domain.getRole());
        return entity;
    }

    public User toDomain(UserEntity entity) {
        if (entity == null) return null;

        return User.restore(
                new UserId(entity.getId()),
                new UserName(entity.getName()),
                new Email(entity.getEmail()),
                new Password(entity.getPassword()),
                entity.getRole(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public void updateEntity(User source, UserEntity target) {
        if (source.getName() != null) target.setName(source.getName().name());
        if (source.getEmail() != null) target.setEmail(source.getEmail().email());
        if (source.getPassword() != null) target.setPassword(source.getPassword().password());
        if (source.getRole() != null) target.setRole(source.getRole());
    }
}
