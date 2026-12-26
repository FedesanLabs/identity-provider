package com.fedesan_labs.identity_provider.admin.controllers.implementations;

import com.fedesan_labs.identity_provider.admin.controllers.interfaces.ClientsController;
import com.fedesan_labs.identity_provider.admin.controllers.requests.CreateClientRequest;
import com.fedesan_labs.identity_provider.admin.controllers.responses.ClientResponse;
import com.fedesan_labs.identity_provider.admin.services.interfaces.ClientsService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class ClientsControllerImpl implements ClientsController {

    private final ClientsService clientsService;

    @Override
    public ClientResponse createClient(CreateClientRequest request) {
        return clientsService.createClient(request);
    }
}
