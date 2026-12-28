package com.fedesan_labs.identity_provider.users.controllers.requests;

public record VerifyEmailRequest(
        String email,
        String code
) {
}
