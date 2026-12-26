package com.fedesan_labs.identity_provider.admin.controllers.interfaces;

import com.fedesan_labs.identity_provider.admin.controllers.requests.CreateClientRequest;
import com.fedesan_labs.identity_provider.admin.controllers.responses.ClientResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequestMapping("/admin/clients")
public interface ClientsController {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientResponse createClient(@RequestBody CreateClientRequest request);
}


