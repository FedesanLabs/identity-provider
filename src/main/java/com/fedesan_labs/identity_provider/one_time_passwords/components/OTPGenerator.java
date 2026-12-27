package com.fedesan_labs.identity_provider.one_time_passwords.components;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Locale;

@Component
@AllArgsConstructor
public class OTPGenerator {
    private final SecureRandom secureRandom;

    public String generate() {
        return String.format(
                Locale.ROOT,
                "%06d",
                secureRandom.nextInt(1_000_000)
        );
    }
}
