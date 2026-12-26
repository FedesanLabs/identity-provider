package com.fedesan_labs.identity_provider.admin.components;

import com.fedesan_labs.identity_provider.admin.data.models.Client;
import com.fedesan_labs.identity_provider.admin.data.models.ClientScope;
import com.fedesan_labs.identity_provider.admin.data.models.Scope;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.ZoneOffset;
import java.util.Locale;

@Component
public class ClientMapper {

    public RegisteredClient toRegisteredClient(Client client) {

        return RegisteredClient
                .withId(client.getId().toString())
                .clientId(client.getClientId())
                .clientName(client.getName())
                .clientSecret(client.getClientSecret())
                .clientSecretExpiresAt(
                        client.getSecretExpiresAt() == null
                                ? null
                                : client.getSecretExpiresAt()
                                .toInstant(ZoneOffset.UTC)
                )
                .clientAuthenticationMethod(
                        ClientAuthenticationMethod.CLIENT_SECRET_BASIC
                )
                .authorizationGrantTypes(grantTypes ->
                        client.getGrantTypes().forEach(grantType ->
                                grantTypes.add(
                                        new AuthorizationGrantType(
                                                grantType.name()
                                                        .toLowerCase(Locale.ROOT)
                                        )
                                )
                        )
                )
                .scopes(scopes ->
                        client.getScopes().stream()
                                .map(ClientScope::getScope)
                                .filter(Scope::isEnabled)
                                .filter(scope ->
                                        scope.getResource().isEnabled()
                                )
                                .map(Scope::getName)
                                .forEach(scopes::add)
                )
                .tokenSettings(
                        TokenSettings.builder()
                                .accessTokenTimeToLive(
                                        Duration.ofSeconds(
                                                client.getAccessTokenTtl()
                                        )
                                )
                                .build()
                )
                .build();
    }
}
