package com.helpdesk.user.infrastructure.http;

import com.helpdesk.user.application.*;
import com.helpdesk.user.infrastructure.http.request.CreateUserRequest;
import com.helpdesk.user.infrastructure.http.request.UpdateUserRequest;
import com.helpdesk.user.infrastructure.http.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final ListAllUsersUseCase listAllUsersUseCase;
    private final FindUserByIdUseCase findUserByIdUseCase;
    private final UpdateUserByIdUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;


    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        var output = createUserUseCase.execute(request.toInput());
        var response = UserResponse.from(output);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public List<UserResponse> listUsers() {
        return listAllUsersUseCase.execute()
                .stream()
                .map(UserResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id) {
        var output = findUserByIdUseCase.execute(id);
        return UserResponse.from(output);
    }

    @PatchMapping("/{id}")
    public UserResponse updateUser(@RequestBody UpdateUserRequest request, @PathVariable String id) {
        var output = updateUserUseCase.execute(request.toInput(), id);
        return UserResponse.from(output);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable String id) {
        deleteUserUseCase.execute(id);
    }

}
