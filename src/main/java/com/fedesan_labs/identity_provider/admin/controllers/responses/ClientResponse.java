package com.fedesan_labs.identity_provider.admin.controllers.responses;

import java.util.Set;

public record ClientResponse(
        String clientId,
        String clientSecret,
        String name,
        Set<String> scopes
) {
}
