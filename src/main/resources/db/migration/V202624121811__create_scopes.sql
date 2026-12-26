INSERT INTO resources (
    id,
    name,
    audience,
    description,
    enabled,
    created_at
) VALUES (
    UUID_TO_BIN(UUID()),
    'Notification Service',
    'notification-service',
    'Servicio centralizado de envío de notificaciones',
    TRUE,
    NOW()
);

INSERT INTO scopes (
    id,
    name,
    description,
    resource_id,
    enabled,
    created_at
) VALUES
(
    UUID_TO_BIN(UUID()),
    'notifications:send',
    'Permite enviar notificaciones',
    (SELECT id FROM resources WHERE audience = 'notification-service'),
    TRUE,
    NOW()
),
(
    UUID_TO_BIN(UUID()),
    'notifications:read',
    'Permite consultar notificaciones',
    (SELECT id FROM resources WHERE audience = 'notification-service'),
    TRUE,
    NOW()
),
(
    UUID_TO_BIN(UUID()),
    'notifications:templates:read',
    'Permite consultar templates de notificaciones',
    (SELECT id FROM resources WHERE audience = 'notification-service'),
    TRUE,
    NOW()
),
(
    UUID_TO_BIN(UUID()),
    'notifications:templates:write',
    'Permite administrar templates de notificaciones',
    (SELECT id FROM resources WHERE audience = 'notification-service'),
    TRUE,
    NOW()
);