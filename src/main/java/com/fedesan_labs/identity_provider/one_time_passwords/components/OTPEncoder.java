package com.fedesan_labs.identity_provider.one_time_passwords.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HexFormat;
import java.util.UUID;

@Component
public class OTPEncoder {

    private final SecretKeySpec secretKey;

    public OTPEncoder(
            @Value("${app.security.otp.secret}") String secret
    ) {
        this.secretKey = new SecretKeySpec(
                Base64.getDecoder().decode(secret),
                "HmacSHA256"
        );
    }

    public String encode(UUID challengeId, String code) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKey);

            String value = challengeId + ":" + code;

            return HexFormat.of().formatHex(
                    mac.doFinal(
                            value.getBytes(StandardCharsets.UTF_8)
                    )
            );
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                    "Error encoding OTP", e
            );
        }
    }

    public boolean matches(
            UUID challengeId,
            String code,
            String hash
    ) {
        return MessageDigest.isEqual(
                encode(challengeId, code)
                        .getBytes(StandardCharsets.UTF_8),
                hash.getBytes(StandardCharsets.UTF_8)
        );
    }
}
