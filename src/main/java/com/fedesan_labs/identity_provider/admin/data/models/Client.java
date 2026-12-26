package com.fedesan_labs.identity_provider.admin.data.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "clients")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Client {

    @Id
    private UUID id = UUID.randomUUID();

    @Column(nullable = false, unique = true, updatable = false)
    private String clientId;

    @Column(nullable = false)
    private String clientSecret;

    @Column(nullable = false)
    private String name;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClientStatus status = ClientStatus.ACTIVE;

    @ElementCollection
    @CollectionTable(
            name = "client_grant_types",
            joinColumns = @JoinColumn(name = "client_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "grant_type", nullable = false)
    private Set<GrantType> grantTypes = new HashSet<>();

    @OneToMany(
            mappedBy = "client",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<ClientScope> scopes = new HashSet<>();

    @Column(nullable = false)
    private Long accessTokenTtl = 300L;

    private LocalDateTime secretExpiresAt;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();

    private LocalDateTime secretRotatedAt;

    public Client(
            String clientId,
            String clientSecret,
            String name,
            String description
    ) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.name = name;
        this.description = description;
        this.grantTypes.add(GrantType.CLIENT_CREDENTIALS);
    }

    public void grantScope(Scope scope) {
        if (!scope.isEnabled() || !scope.getResource().isEnabled()) {
            throw new IllegalArgumentException(
                    "Scope is not available"
            );
        }

        boolean alreadyGranted = scopes.stream()
                .anyMatch(clientScope ->
                        clientScope.getScope().getId()
                                .equals(scope.getId())
                );

        if (!alreadyGranted) {
            scopes.add(new ClientScope(this, scope));
        }
    }
}