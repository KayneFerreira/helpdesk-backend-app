package com.helpdesk.user.infrastructure.persistence.repository;

import com.helpdesk.user.domain.User;
import com.helpdesk.user.domain.UserRepository;
import com.helpdesk.shared.ResourceNotFoundException;
import com.helpdesk.user.infrastructure.persistence.entity.UserEntity;
import com.helpdesk.user.infrastructure.persistence.mapper.UserEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final JpaUserRepository repository;
    private final UserEntityMapper mapper;

    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        return mapper.toDomain(repository.save(entity));
    }

    @Override
    public List<User> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public User findById(String id) {
        return repository.findById(UUID.fromString(id))
                .map(mapper::toDomain)
                .orElseThrow(() -> new ResourceNotFoundException("User not found. ID: " + id));
    }

    @Override
    public User update(User user, String id) {
        return repository.findById(UUID.fromString(id))
                .map(entity -> {
                    mapper.updateEntity(user, entity);
                    return repository.save(entity);
                })
                .map(mapper::toDomain)
                .orElseThrow(() -> new ResourceNotFoundException("User not found. ID: " + id));
    }

    @Override
    public void deleteById(String id) {
        UUID uuid = UUID.fromString(id);

        if(!repository.existsById(uuid)) {
            throw new ResourceNotFoundException("User not found. ID: " + id);
        }
        repository.deleteById(uuid);
    }
}
