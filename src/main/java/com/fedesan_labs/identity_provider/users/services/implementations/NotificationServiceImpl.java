package com.fedesan_labs.identity_provider.users.services.implementations;

import com.fedesan_labs.identity_provider.users.clients.requests.SendEmailRequest;
import com.fedesan_labs.identity_provider.users.clients.rest.NotificationServiceRestClient;
import com.fedesan_labs.identity_provider.users.services.interfaces.NotificationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;

@AllArgsConstructor
@Component
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationServiceRestClient notificationServiceRestClient;

    @Override
    public void sendEmail(String email, String idempotencyKey, String otp, long expirationMinutes, String applicationName, String firstName) {
        try {
            notificationServiceRestClient.sendNotification(buildRequest(email, idempotencyKey, otp, expirationMinutes, applicationName, firstName));
        } catch (Exception e) {
            log.error("Error sending notification with key {}", idempotencyKey, e);
        }
    }

    private SendEmailRequest buildRequest(String email, String idempotencyKey, String otp, long expirationMinutes, String applicationName, String firstName) {
        return new SendEmailRequest(
                "EMAIL",
                "EMAIL_VERIFICATION",
                email,
                idempotencyKey,
                Map.of(
                        "applicationName", applicationName,
                        "firstName", firstName,
                        "otp", otp,
                        "expirationMinutes", expirationMinutes,
                        "year", LocalDate.now().getYear()

                )
        );
    }
}
