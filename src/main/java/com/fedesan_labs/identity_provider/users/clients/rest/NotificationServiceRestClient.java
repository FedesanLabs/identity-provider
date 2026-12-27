package com.fedesan_labs.identity_provider.users.clients.rest;

import com.fedesan_labs.identity_provider.users.clients.requests.SendEmailRequest;
import com.fedesan_labs.identity_provider.users.clients.rest.base.BaseIdpRestClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.net.URI;

@Component
@Slf4j
public class NotificationServiceRestClient extends BaseIdpRestClient {

    private String sendEmailPath;

    public NotificationServiceRestClient(
            RestClient notificationServiceClient,
            @Value("${app.clients.notification-service.paths.send-notification}")
            String sendEmailPath
    ) {
        super(notificationServiceClient);
        this.sendEmailPath = sendEmailPath;
    }

    public void sendNotification(SendEmailRequest request) {
        try {

            post(
                    request,
                    URI.create(sendEmailPath)
            );
        } catch (Exception e) {
            log.error("Error sending notification", e);
        }
    }


}
