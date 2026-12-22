package com.helpdesk.user.application;

import com.helpdesk.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteUserUseCase {

    private final UserRepository repository;

    public void execute(String id) {
        repository.deleteById(id);
    }
}
