package com.fedesan_labs.identity_provider.users.clients.requests;

import java.util.Map;

public record SendEmailRequest(
        String channel,
        String template,
        String recipient,
        String idempotencyKey,
        Map<String, Object> parameters
) {
}
