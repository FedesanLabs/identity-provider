package com.fedesan_labs.identity_provider.users.controllers.interfaces;

import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.ResendVerificationCodeRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.VerifyEmailRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequestMapping("/users")
public interface UserController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void createUser(@RequestBody CreateUserRequest createUserRequest);

    @PostMapping("/email/verify")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void verifyEmail(@RequestBody VerifyEmailRequest verifyEmailRequest);

    @PostMapping("/email/resend-verification-code")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void resendVerificationcode(@RequestBody ResendVerificationCodeRequest request);

}
