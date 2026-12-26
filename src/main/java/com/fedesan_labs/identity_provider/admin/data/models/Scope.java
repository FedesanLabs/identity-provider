package com.fedesan_labs.identity_provider.admin.data.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "scopes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Scope {

    @Id
    private UUID id = UUID.randomUUID();

    @Column(nullable = false, unique = true, updatable = false)
    private String name;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "resource_id", nullable = false)
    private Resource resource;

    @Column(nullable = false)
    private boolean enabled = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
