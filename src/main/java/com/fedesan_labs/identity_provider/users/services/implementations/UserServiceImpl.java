package com.fedesan_labs.identity_provider.users.services.implementations;

import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import com.fedesan_labs.identity_provider.users.data.models.User;
import com.fedesan_labs.identity_provider.users.data.repositories.UserRepository;
import com.fedesan_labs.identity_provider.users.services.interfaces.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.*;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void createUser(CreateUserRequest createUserRequest) {
        validatePasswords(createUserRequest);

        try {
            userRepository.save(new User(createUserRequest.username(), createUserRequest.password(), createUserRequest.email()));
        } catch (Exception e) {
            log.error("Error creating user", e);
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Error creating user");
        }
    }

    private static void validatePasswords(CreateUserRequest createUserRequest) {
        if (createUserRequest.password().equals(createUserRequest.repeatedPassword())) {
            throw new ResponseStatusException(BAD_REQUEST, "Passwords are not equals");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository
                .findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "username does not exists"));
    }
}
