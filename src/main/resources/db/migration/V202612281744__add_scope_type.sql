-- Incorporar el tipo de scope
ALTER TABLE scopes
    ADD COLUMN type VARCHAR(20) NOT NULL DEFAULT 'API';

-- Permitir scopes sin recurso asociado
ALTER TABLE scopes
    MODIFY COLUMN resource_id BINARY(16) NULL;

-- Validar la consistencia entre el tipo y el recurso
ALTER TABLE scopes
    ADD CONSTRAINT chk_scope_type_resource
    CHECK (
        (type = 'API' AND resource_id IS NOT NULL)
        OR
        (type = 'OIDC' AND resource_id IS NULL)
    );

-- Registrar los scopes de OpenID Connect
INSERT INTO scopes (
    id,
    name,
    description,
    enabled,
    created_at,
    resource_id,
    type
)
VALUES
    (UUID_TO_BIN(UUID()), 'openid', 'OpenID Connect authentication', TRUE, NOW(), NULL, 'OIDC'),
    (UUID_TO_BIN(UUID()), 'profile', 'Access to user profile', TRUE, NOW(), NULL, 'OIDC'),
    (UUID_TO_BIN(UUID()), 'email', 'Access to user email', TRUE, NOW(), NULL, 'OIDC'),
    (UUID_TO_BIN(UUID()), 'phone', 'Access to user phone number', TRUE, NOW(), NULL, 'OIDC'),
    (UUID_TO_BIN(UUID()), 'address', 'Access to user address', TRUE, NOW(), NULL, 'OIDC');