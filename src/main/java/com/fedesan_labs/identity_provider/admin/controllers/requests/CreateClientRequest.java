package com.fedesan_labs.identity_provider.admin.controllers.requests;


import java.util.Set;

public record CreateClientRequest(
        String name,
        String clientId,
        String description,
        Set<String> scopes
) {
}
