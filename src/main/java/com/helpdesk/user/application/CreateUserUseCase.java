package com.helpdesk.user.application;

import com.helpdesk.user.application.dto.CreateUserInput;
import com.helpdesk.user.application.dto.UserOutput;
import com.helpdesk.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;

    public UserOutput execute(CreateUserInput input) {
        var user = input.toDomain();
        var saved = userRepository.save(user);
        return UserOutput.from(saved);
    }
}
