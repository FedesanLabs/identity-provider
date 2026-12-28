package com.fedesan_labs.identity_provider.admin.components.admin_bootstrap;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security.bootstrap.admin")
public record AdminBootstrapProperties(
        boolean enabled,
        String username,
        String password,
        String email
) {}
