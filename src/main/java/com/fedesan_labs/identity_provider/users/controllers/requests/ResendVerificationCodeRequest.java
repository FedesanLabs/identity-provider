package com.fedesan_labs.identity_provider.users.controllers.requests;

public record ResendVerificationCodeRequest(
        String email,
        String idempotencyKey,
        String applicationName
) {
}
