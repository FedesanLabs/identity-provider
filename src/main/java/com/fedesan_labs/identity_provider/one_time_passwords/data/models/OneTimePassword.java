package com.fedesan_labs.identity_provider.one_time_passwords.data.models;

import com.fedesan_labs.identity_provider.users.data.models.User;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "one_time_passwords")
@NoArgsConstructor
public class OneTimePassword {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OneTimePasswordPurpose purpose;

    @Column(nullable = false)
    private String codeHash;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OneTimePasswordStatus status = OneTimePasswordStatus.ACTIVE;

    @Column(nullable = false)
    private int attempts = 0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime usedAt = null;

    @Id
    private UUID id = UUID.randomUUID();

    public OneTimePassword(User user, OneTimePasswordPurpose purpose, String codeHash, LocalDateTime expiresAt) {
        this.user = user;
        this.purpose = purpose;
        this.codeHash = codeHash;
        this.expiresAt = expiresAt;
    }

    public void revoke() {
        this.status = OneTimePasswordStatus.REVOKED;
    }
}
