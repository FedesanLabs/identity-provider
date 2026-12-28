package com.fedesan_labs.identity_provider.users.services.interfaces;

public interface NotificationService {
    void sendEmail(String email, String idempotencyKey, String otp, long expirationMinutes, String applicationName, String firstName);
}
