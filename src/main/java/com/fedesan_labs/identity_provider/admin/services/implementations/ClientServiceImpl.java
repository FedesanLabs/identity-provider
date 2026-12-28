package com.fedesan_labs.identity_provider.admin.services.implementations;

import com.fedesan_labs.identity_provider.admin.components.ClientSecretGenerator;
import com.fedesan_labs.identity_provider.admin.controllers.requests.CreateClientRequest;
import com.fedesan_labs.identity_provider.admin.controllers.responses.ClientResponse;
import com.fedesan_labs.identity_provider.admin.data.models.Client;
import com.fedesan_labs.identity_provider.admin.data.models.Scope;
import com.fedesan_labs.identity_provider.admin.data.repositories.ClientRepository;
import com.fedesan_labs.identity_provider.admin.data.repositories.ScopeRepository;
import com.fedesan_labs.identity_provider.admin.services.interfaces.ClientsService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@AllArgsConstructor
@Service
public class ClientServiceImpl implements ClientsService {

    private final ClientRepository clientRepository;
    private final ScopeRepository scopeRepository;
    private final ClientSecretGenerator clientSecretGenerator;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public ClientResponse createClient(
            CreateClientRequest request
    ) {
        validateClientId(request.clientId());

        List<Scope> scopes = resolveScopes(request.scopes());
        String rawSecret = null;
        String encodedSecret = null;

        if (!request.isPublic()) {
            rawSecret = clientSecretGenerator.generate();
            encodedSecret = passwordEncoder.encode(rawSecret);
        }

        Client client = new Client(
                request.clientId(),
                encodedSecret,
                request.name(),
                request.description()
        );

        scopes.forEach(client::grantScope);
        client.setGrantTypes(request.grantTypes());
        client.setRedirectUris(request.redirectUris());

        clientRepository.save(client);

        return new ClientResponse(
                client.getClientId(),
                rawSecret,
                client.getName(),
                scopes.stream()
                        .map(Scope::getName)
                        .collect(Collectors.toSet())
        );
    }

    private void validateClientId(String clientId) {
        if (clientRepository.existsByClientId(clientId)) {
            throw new ResponseStatusException(BAD_REQUEST, "Client ID already exists");
        }
    }

    private List<Scope> resolveScopes(Set<String> requestedScopes) {
        List<Scope> scopes = scopeRepository
                .findAvailableScopesByNames(requestedScopes);

        Set<String> resolvedScopes = scopes.stream()
                .map(Scope::getName)
                .collect(Collectors.toSet());

        Set<String> missingScopes = new HashSet<>(requestedScopes);
        missingScopes.removeAll(resolvedScopes);

        if (!missingScopes.isEmpty()) {
            throw new ResponseStatusException(BAD_REQUEST, "Missing scopes");
        }

        return scopes;
    }
}
