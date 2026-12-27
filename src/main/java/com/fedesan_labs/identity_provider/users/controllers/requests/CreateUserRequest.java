package com.fedesan_labs.identity_provider.users.controllers.requests;

public record CreateUserRequest(
        String username,
        String password,
        String repeatedPassword,
        String email,
        String firstName,
        String lastName,
        String idempotencyKey,
        String applicationName
) {
}
