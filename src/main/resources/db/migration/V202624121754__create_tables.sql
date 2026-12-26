CREATE TABLE clients (
    id BINARY(16) NOT NULL,
    client_id VARCHAR(255) NOT NULL,
    client_secret VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
    access_token_ttl BIGINT NOT NULL DEFAULT 300,
    secret_expires_at DATETIME(6),
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    secret_rotated_at DATETIME(6),

    CONSTRAINT pk_clients PRIMARY KEY (id),
    CONSTRAINT uk_clients_client_id UNIQUE (client_id),
    CONSTRAINT chk_clients_status
        CHECK (status IN ('ACTIVE', 'SUSPENDED', 'REVOKED')),
    CONSTRAINT chk_clients_access_token_ttl
        CHECK (access_token_ttl > 0)
);

CREATE TABLE client_grant_types (
    client_id BINARY(16) NOT NULL,
    grant_type VARCHAR(50) NOT NULL,

    CONSTRAINT pk_client_grant_types
        PRIMARY KEY (client_id, grant_type),

    CONSTRAINT fk_client_grant_types_client
        FOREIGN KEY (client_id) REFERENCES clients (id),

    CONSTRAINT chk_client_grant_types
        CHECK (grant_type IN (
            'CLIENT_CREDENTIALS',
            'AUTHORIZATION_CODE',
            'REFRESH_TOKEN'
        ))
);

CREATE TABLE resources (
    id BINARY(16) NOT NULL,
    name VARCHAR(255) NOT NULL,
    audience VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_resources PRIMARY KEY (id),
    CONSTRAINT uk_resources_audience UNIQUE (audience)
);

CREATE TABLE scopes (
    id BINARY(16) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    resource_id BINARY(16) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_scopes PRIMARY KEY (id),
    CONSTRAINT uk_scopes_name UNIQUE (name),

    CONSTRAINT fk_scopes_resource
        FOREIGN KEY (resource_id) REFERENCES resources (id)
);

CREATE TABLE client_scopes (
    id BINARY(16) NOT NULL,
    client_id BINARY(16) NOT NULL,
    scope_id BINARY(16) NOT NULL,
    granted_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_client_scopes PRIMARY KEY (id),

    CONSTRAINT uk_client_scope
        UNIQUE (client_id, scope_id),

    CONSTRAINT fk_client_scopes_client
        FOREIGN KEY (client_id) REFERENCES clients (id),

    CONSTRAINT fk_client_scopes_scope
        FOREIGN KEY (scope_id) REFERENCES scopes (id)
);