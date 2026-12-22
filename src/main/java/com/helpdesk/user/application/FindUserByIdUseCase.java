package com.helpdesk.user.application;

import com.helpdesk.user.application.dto.UserOutput;
import com.helpdesk.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindUserByIdUseCase {

    private final UserRepository userRepository;

    public UserOutput execute(String id) {
        return UserOutput.from(userRepository.findById(id));
    }
}
