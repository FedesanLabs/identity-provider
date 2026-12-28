package com.fedesan_labs.identity_provider.users.clients.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.AuthorizedClientServiceOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProviderBuilder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.client.OAuth2ClientHttpRequestInterceptor;
import org.springframework.security.oauth2.client.web.client.RequestAttributePrincipalResolver;
import org.springframework.web.client.RestClient;

import static org.springframework.security.oauth2.client.web.client.RequestAttributePrincipalResolver.principal;

@Configuration
public class RestClientConfig {

    @Bean
    public OAuth2AuthorizedClientManager authorizedClientManager(
            ClientRegistrationRepository registrationRepository,
            OAuth2AuthorizedClientService authorizedClientService
    ) {
        var provider = OAuth2AuthorizedClientProviderBuilder
                .builder()
                .clientCredentials()
                .build();

        var manager =
                new AuthorizedClientServiceOAuth2AuthorizedClientManager(
                        registrationRepository,
                        authorizedClientService
                );

        manager.setAuthorizedClientProvider(provider);

        return manager;
    }

    @Bean
    public RestClient notificationServiceClient(
            RestClient.Builder builder,
            OAuth2AuthorizedClientManager authorizedClientManager,
            OAuth2AuthorizedClientService authorizedClientService,
            @Value("${app.clients.notification-service.host}") String baseUrl
    ) {
        var interceptor = new OAuth2ClientHttpRequestInterceptor(
                authorizedClientManager
        );

        interceptor.setClientRegistrationIdResolver(
                request -> "notification-service"
        );

        interceptor.setPrincipalResolver(
                new RequestAttributePrincipalResolver()
        );

        interceptor.setAuthorizationFailureHandler(
                OAuth2ClientHttpRequestInterceptor
                        .authorizationFailureHandler(authorizedClientService)
        );

        return builder
                .baseUrl(baseUrl)
                .defaultRequest(request ->
                        request.attributes(principal("identity-provider"))
                )
                .requestInterceptor(interceptor)
                .build();
    }
}
