package com.fedesan_labs.identity_provider.users.controllers.implementations;

import com.fedesan_labs.identity_provider.users.controllers.interfaces.UserController;
import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.ResendVerificationCodeRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.VerifyEmailRequest;
import com.fedesan_labs.identity_provider.users.services.interfaces.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserService userService;

    @Override
    public void createUser(CreateUserRequest createUserRequest) {
        userService.createUser(createUserRequest);
    }

    @Override
    public void verifyEmail(VerifyEmailRequest verifyEmailRequest) {
        userService.verifyUserEmail(verifyEmailRequest);
    }

    @Override
    public void resendVerificationcode(ResendVerificationCodeRequest request) {
        userService.resendVeritifactionCode(request);
    }
}
