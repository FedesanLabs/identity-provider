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
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    @Value("${app.security.otp.expiration-minutes}")
    private Long expirationMinutes;
    private final OneTimePasswordRepository oneTimePasswordRepository;
    private final OTPEncoder otpEncoder;
    private final OTPGenerator otpGenerator;
    private final TransactionTemplate transactionTemplate;

    @Override
    @Transactional
    public OTP createOtp(OneTimePasswordPurpose purpose, User user) {

        List<OneTimePassword> activeOtps = getAllByUserAndStatusActive(user);
        activeOtps.forEach(OneTimePassword::revoke);

        String code = otpGenerator.generate();
        OneTimePassword otp = new OneTimePassword(
                user,
                purpose,
                LocalDateTime.now().plusMinutes(expirationMinutes)
        );
        otp.setCodeHash(otpEncoder.encode(otp.getId(), code));

        oneTimePasswordRepository.save(otp);

        return new OTP(code, expirationMinutes);
    }

    @Override
    public void validateOtp(String otp, User user) {
        getByUserAndStatusIsActive(user)
                .ifPresentOrElse(
                        code -> {
                            code.plusAttempt();
                            if (code.isValid() && otpMatches(otp, code)) {
                                code.use();
                                oneTimePasswordRepository.save(code);
                            } else {
                                oneTimePasswordRepository.save(code);
                                throw new ResponseStatusException(BAD_REQUEST, "Inserted code is not valid");

                            }
                        },
                        () -> {
                            throw new ResponseStatusException(BAD_REQUEST, "There isn't active code for inserted email");
                        }
                );


    }

    private boolean otpMatches(String otp, OneTimePassword code) {
        return otpEncoder.matches(code.getId(), otp, code.getCodeHash());
    }

    private Optional<OneTimePassword> getByUserAndStatusIsActive(User user) {
        return oneTimePasswordRepository.findByUserAndStatusIsActive(user);
    }

    private List<OneTimePassword> getAllByUserAndStatusActive(User user) {
        return oneTimePasswordRepository.findAllByUserAndStatusIsActive(user);
    }
}
