package com.helpdesk.user.application;

import com.helpdesk.user.application.dto.UpdateUserInput;
import com.helpdesk.user.application.dto.UserOutput;
import com.helpdesk.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateUserByIdUseCase {

    private final UserRepository repository;

    public UserOutput execute(UpdateUserInput input, String id) {
        var user = input.toDomain();
        var updated = repository.update(user, id);
        return UserOutput.from(updated);
    }
}
