package com.fedesan_labs.identity_provider.users.services.interfaces;

import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    void createUser(CreateUserRequest createUserRequest);
}
