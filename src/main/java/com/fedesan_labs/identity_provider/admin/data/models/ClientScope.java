package com.fedesan_labs.identity_provider.admin.data.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "client_scopes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_client_scope",
                        columnNames = {"client_id", "scope_id"}
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientScope {

    @Id
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scope_id", nullable = false)
    private Scope scope;

    @Column(nullable = false, updatable = false)
    private LocalDateTime grantedAt = LocalDateTime.now();

    public ClientScope(Client client, Scope scope) {
        this.client = client;
        this.scope = scope;
    }
}
