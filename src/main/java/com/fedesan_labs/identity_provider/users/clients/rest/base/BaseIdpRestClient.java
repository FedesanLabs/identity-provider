package com.fedesan_labs.identity_provider.users.clients.rest.base;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.client.RestClient;

import java.net.URI;

@Slf4j
public abstract class BaseIdpRestClient {
    private final RestClient restClient;

    public BaseIdpRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    protected void post(Object requestBody, URI uri) {
        try {
            restClient
                .post()
                .uri(uri)
                .body(requestBody)
                .retrieve()
                .toBodilessEntity();
        } catch (Exception e) {
            log.error("Error sending HTTP request", e);
        }
    }
}
