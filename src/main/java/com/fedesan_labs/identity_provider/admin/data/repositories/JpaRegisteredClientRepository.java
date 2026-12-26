package com.fedesan_labs.identity_provider.admin.data.repositories;

import com.fedesan_labs.identity_provider.admin.components.ClientMapper;
import com.fedesan_labs.identity_provider.admin.data.models.Client;
import com.fedesan_labs.identity_provider.admin.data.models.ClientStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaRegisteredClientRepository implements RegisteredClientRepository {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public RegisteredClient findById(String id) {
        return clientRepository.findById(UUID.fromString(id))
                .filter(this::isActive)
                .map(clientMapper::toRegisteredClient)
                .orElse(null);
    }

    @Override
    public RegisteredClient findByClientId(String clientId) {
        return clientRepository.findByClientId(clientId)
                .filter(this::isActive)
                .map(clientMapper::toRegisteredClient)
                .orElse(null);
    }

    @Override
    public void save(RegisteredClient registeredClient) {
        throw new UnsupportedOperationException(
                "Clients must be managed through ClientService"
        );
    }

    private boolean isActive(Client client) {
        return ClientStatus.ACTIVE.equals(client.getStatus());
    }
}
