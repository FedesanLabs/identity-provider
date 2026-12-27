package com.fedesan_labs.identity_provider.users.clients.rest;

import com.fedesan_labs.identity_provider.users.clients.requests.SendEmailRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class NotificationServiceRestClient {

    @Value("${app.clients.notification-service.paths.send-notification}")
    private String sendEmailPath;
    private final RestClient restClient;

    public void sendNotification(SendEmailRequest request) {
        restClient
                .post()
                .uri(sendEmailPath)
                .body(request);
    }


}
