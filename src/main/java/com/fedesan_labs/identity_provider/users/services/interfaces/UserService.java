package com.fedesan_labs.identity_provider.users.services.interfaces;

import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.ResendVerificationCodeRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.VerifyEmailRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    void createUser(CreateUserRequest createUserRequest);

    void verifyUserEmail(VerifyEmailRequest verifyEmailRequest);

    void resendVeritifactionCode(ResendVerificationCodeRequest request);
}
