package com.fedesan_labs.identity_provider.exceptions.custom_errors;

import lombok.Builder;
import org.springframework.http.HttpStatusCode;

@Builder
public record ApiError(
        String message,
        HttpStatusCode statusCode
) {
}
