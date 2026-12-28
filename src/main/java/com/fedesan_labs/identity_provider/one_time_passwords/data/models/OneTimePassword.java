package com.fedesan_labs.identity_provider.one_time_passwords.data.models;

import com.fedesan_labs.identity_provider.users.data.models.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "one_time_passwords")
@NoArgsConstructor
@Getter
public class OneTimePassword {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OneTimePasswordPurpose purpose;

    @Setter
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

    public OneTimePassword(User user, OneTimePasswordPurpose purpose, LocalDateTime expiresAt) {
        this.user = user;
        this.purpose = purpose;
        this.expiresAt = expiresAt;
    }

    public void revoke() {
        changeStatus(OneTimePasswordStatus.REVOKED);
    }

    public void use() {
        this.usedAt = LocalDateTime.now();
        changeStatus(OneTimePasswordStatus.USED);
    }


    public boolean isValid() {
        return thereAreRemainingAttempts() && isNotExpired() && isActive();
    }

    private boolean thereAreRemainingAttempts() {
        if (attempts < 3) {
            return true;
        } else {
            this.revoke();
            return false;
        }
    }

    public boolean isActive() {
        return this.status == OneTimePasswordStatus.ACTIVE;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    private boolean isNotExpired() {
        return true; //!this.isExpired();
    }

    private void changeStatus(OneTimePasswordStatus status) {
        this.status = status;
    }

    public void plusAttempt() {
        this.attempts = attempts + 1;
    }

}
