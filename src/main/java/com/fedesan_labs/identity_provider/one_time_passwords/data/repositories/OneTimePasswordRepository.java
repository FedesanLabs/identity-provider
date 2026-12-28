package com.fedesan_labs.identity_provider.one_time_passwords.data.repositories;

import com.fedesan_labs.identity_provider.one_time_passwords.data.models.OneTimePassword;
import com.fedesan_labs.identity_provider.users.data.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OneTimePasswordRepository extends JpaRepository<OneTimePassword, UUID> {
    @Query("""
        SELECT otp FROM OneTimePassword otp
        WHERE otp.user = :user
        AND otp.status = ACTIVE
    """)
    List<OneTimePassword> findAllByUserAndStatusIsActive(User user);

    @Query("""
        SELECT otp FROM OneTimePassword otp
        WHERE otp.user = :user
        AND otp.status = ACTIVE
    """)
    Optional<OneTimePassword> findByUserAndStatusIsActive(User user);
}
