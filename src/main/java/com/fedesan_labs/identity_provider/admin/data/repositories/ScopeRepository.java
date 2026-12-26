package com.fedesan_labs.identity_provider.admin.data.repositories;

import com.fedesan_labs.identity_provider.admin.data.models.Scope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface ScopeRepository extends JpaRepository<Scope, UUID> {

    @Query("""
        SELECT s
        FROM Scope s
        JOIN FETCH s.resource r
        WHERE s.name IN :names
          AND s.enabled = true
          AND r.enabled = true
        """)
    List<Scope> findAvailableScopesByNames(
            @Param("names") Set<String> names
    );

    @Query("""
        SELECT DISTINCT r.audience
        FROM Scope s
        JOIN s.resource r
        WHERE s.name IN :authorizedScopes
        AND s.enabled = true
        """)
    List<String> findDistinctAudiencesByScopeNames(
            @Param("authorizedScopes") Set<String> authorizedScopes
    );
}
