package com.fedesan_labs.identity_provider.one_time_passwords.services.implementations;

import com.fedesan_labs.identity_provider.one_time_passwords.components.OTPEncoder;
import com.fedesan_labs.identity_provider.one_time_passwords.components.OTPGenerator;
import com.fedesan_labs.identity_provider.one_time_passwords.data.dtos.OTP;
import com.fedesan_labs.identity_provider.one_time_passwords.data.models.OneTimePassword;
import com.fedesan_labs.identity_provider.one_time_passwords.data.models.OneTimePasswordPurpose;
import com.fedesan_labs.identity_provider.one_time_passwords.data.repositories.OneTimePasswordRepository;
import com.fedesan_labs.identity_provider.one_time_passwords.services.interfaces.OtpService;
import com.fedesan_labs.identity_provider.users.data.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    @Value("${app.security.otp.expiration-minutes}")
    private Long expirationMinutes;
    private final OneTimePasswordRepository oneTimePasswordRepository;
    private final OTPEncoder otpEncoder;
    private final OTPGenerator otpGenerator;

    @Override
    @Transactional
    public OTP createOtp(OneTimePasswordPurpose purpose, User user) {

        List<OneTimePassword> activeOtps = oneTimePasswordRepository.findAllByUserAndStatusIsActive(user);
        activeOtps.forEach(OneTimePassword::revoke);

        String code = otpGenerator.generate();
        oneTimePasswordRepository.save(new OneTimePassword(
                user,
                purpose,
                otpEncoder.encode(UUID.randomUUID(), code),
                LocalDateTime.now().plusMinutes(expirationMinutes)
        ));

        return new OTP(code, expirationMinutes);
    }

    @Override
    public void validateOtp(OTP otp) {

    }
}
