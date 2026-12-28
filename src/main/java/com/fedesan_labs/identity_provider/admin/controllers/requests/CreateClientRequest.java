package com.fedesan_labs.identity_provider.admin.controllers.requests;


import com.fedesan_labs.identity_provider.admin.data.models.GrantType;

import java.util.Set;

public record CreateClientRequest(
        String name,
        String clientId,
        String description,
        Set<GrantType> grantTypes,
        Set<String> redirectUris,
        Set<String> scopes,
        boolean isPublic
) {
}
