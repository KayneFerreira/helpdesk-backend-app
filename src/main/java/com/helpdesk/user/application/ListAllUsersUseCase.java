package com.helpdesk.user.application;

import com.helpdesk.user.application.dto.UserOutput;
import com.helpdesk.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListAllUsersUseCase {

    private final UserRepository userRepository;

    public List<UserOutput> execute() {
        return userRepository.findAll()
                .stream()
                .map(UserOutput::from)
                .toList();
    }
}
