package com.fedesan_labs.identity_provider.admin.services.interfaces;

import com.fedesan_labs.identity_provider.admin.controllers.requests.CreateClientRequest;
import com.fedesan_labs.identity_provider.admin.controllers.responses.ClientResponse;

public interface ClientsService {
    ClientResponse createClient(CreateClientRequest request);
}
