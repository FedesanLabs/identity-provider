package com.fedesan_labs.identity_provider.admin.components.admin_bootstrap;

import com.fedesan_labs.identity_provider.users.data.models.Profile;
import com.fedesan_labs.identity_provider.users.data.models.User;
import com.fedesan_labs.identity_provider.users.data.models.UserStatus;
import com.fedesan_labs.identity_provider.users.data.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Set;

@Component
@RequiredArgsConstructor
@EnableConfigurationProperties(AdminBootstrapProperties.class)
@Slf4j
public class AdminBootstrap implements ApplicationRunner {

    private final AdminBootstrapProperties properties;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {

        if (!properties.enabled()) {
            return;
        }

        if (userRepository.existsByUsername(properties.username())) {
            log.info("Bootstrap user already exists");
            return;
        }

        if (!StringUtils.hasText(properties.password())
                || !StringUtils.hasText(properties.email())) {
            throw new IllegalStateException(
                    "Admin bootstrap credentials are missing"
            );
        }

        Profile profile = new Profile("admin", "admin", "fede14.sanchez@gmail.com");
        User user = new User(profile, properties.username(), passwordEncoder.encode(properties.password()), UserStatus.ACTIVE, Set.of("ROLE_ADMIN"));
        userRepository.save(user);

        log.info("Bootstrap administrator created successfully");
    }
}
