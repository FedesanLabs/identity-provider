CREATE TABLE profiles (
    id BINARY(16) NOT NULL,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255),

    CONSTRAINT pk_profiles PRIMARY KEY (id),
    CONSTRAINT uk_profiles_email UNIQUE (email)
);

CREATE TABLE users (
    id BINARY(16) NOT NULL,
    profile_id BINARY(16),
    username VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,

    CONSTRAINT pk_users PRIMARY KEY (id),
    CONSTRAINT uk_users_username UNIQUE (username),
    CONSTRAINT uk_users_profile UNIQUE (profile_id),

    CONSTRAINT fk_users_profile
        FOREIGN KEY (profile_id)
        REFERENCES profiles (id)
);

CREATE TABLE user_authorities (
    user_id BINARY(16) NOT NULL,
    authority VARCHAR(255) NOT NULL,

    CONSTRAINT pk_user_authorities
        PRIMARY KEY (user_id, authority),

    CONSTRAINT fk_user_authorities_user
        FOREIGN KEY (user_id)
        REFERENCES users (id)
        ON DELETE CASCADE
);