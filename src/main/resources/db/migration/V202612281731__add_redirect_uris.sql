CREATE TABLE client_redirect_uris (
    client_id BINARY(16) NOT NULL,
    redirect_uri VARCHAR(2048) NOT NULL,

    CONSTRAINT fk_client_redirect_uris_client
        FOREIGN KEY (client_id)
        REFERENCES clients(id)
        ON DELETE CASCADE
);

ALTER TABLE client_redirect_uris
ADD COLUMN redirect_uri_hash BINARY(32)
    GENERATED ALWAYS AS (
        UNHEX(SHA2(redirect_uri, 256))
    ) STORED,
ADD CONSTRAINT uk_client_redirect_uri
    UNIQUE (client_id, redirect_uri_hash);

-- DROP TABLE client_redirect_uris;