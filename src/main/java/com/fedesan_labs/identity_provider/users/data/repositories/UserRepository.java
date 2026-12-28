package com.fedesan_labs.identity_provider.users.data.repositories;

import com.fedesan_labs.identity_provider.users.data.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<UserDetails> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<User> findByProfile_email(String email);
}
