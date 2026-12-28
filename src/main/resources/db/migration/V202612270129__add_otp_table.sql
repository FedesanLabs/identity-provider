CREATE TABLE one_time_passwords (
    id BINARY(16) NOT NULL,
    user_id BINARY(16) NOT NULL,
    purpose VARCHAR(255) NOT NULL,
    code_hash VARCHAR(255) NOT NULL,
    status VARCHAR(255) NOT NULL,
    attempts INT NOT NULL DEFAULT 0,
    expires_at DATETIME(6) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    used_at DATETIME(6),

    CONSTRAINT pk_otp_challenges
        PRIMARY KEY (id),

    CONSTRAINT fk_otp_challenges_user
        FOREIGN KEY (user_id)
        REFERENCES users (id),

    INDEX idx_otp_user_purpose_status (
        user_id,
        purpose,
        status
    )
);