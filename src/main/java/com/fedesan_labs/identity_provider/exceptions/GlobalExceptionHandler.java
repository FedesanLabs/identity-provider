package com.fedesan_labs.identity_provider.exceptions;

import com.fedesan_labs.identity_provider.exceptions.custom_errors.ApiError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = ResponseStatusException.class)
    public ResponseEntity<ApiError> responseStatusExceptionHandler(ResponseStatusException e) {
        return ResponseEntity
                .status(e.getStatusCode())
                .body(
                        ApiError
                                .builder()
                                .statusCode(e.getStatusCode())
                                .message(e.getReason())
                                .build()
                );
    }

}
