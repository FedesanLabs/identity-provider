CREATE TABLE client_authentication_methods (
    client_id BINARY(16) NOT NULL,
    authentication_method VARCHAR(50) NOT NULL,

    PRIMARY KEY (client_id, authentication_method),

    CONSTRAINT fk_client_authentication_methods_client
        FOREIGN KEY (client_id)
        REFERENCES clients(id)
        ON DELETE CASCADE
);