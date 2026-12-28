package com.fedesan_labs.identity_provider.users.services.implementations;

import com.fedesan_labs.identity_provider.one_time_passwords.data.dtos.OTP;
import com.fedesan_labs.identity_provider.one_time_passwords.services.interfaces.OtpService;
import com.fedesan_labs.identity_provider.users.controllers.requests.CreateUserRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.ResendVerificationCodeRequest;
import com.fedesan_labs.identity_provider.users.controllers.requests.VerifyEmailRequest;
import com.fedesan_labs.identity_provider.users.data.models.Profile;
import com.fedesan_labs.identity_provider.users.data.models.User;
import com.fedesan_labs.identity_provider.users.data.repositories.UserRepository;
import com.fedesan_labs.identity_provider.users.services.interfaces.NotificationService;
import com.fedesan_labs.identity_provider.users.services.interfaces.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static com.fedesan_labs.identity_provider.one_time_passwords.data.models.OneTimePasswordPurpose.EMAIL_VERITIFACTION;
import static org.springframework.http.HttpStatus.*;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final NotificationService notificationService;
    private final UserRepository userRepository;
    private final OtpService otpService;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void createUser(CreateUserRequest createUserRequest) {
        validatePasswords(createUserRequest);

        try {
            User user = createAndSaveUser(createUserRequest);
            createAndSendOtp(createUserRequest.idempotencyKey(), createUserRequest.applicationName(), user);
        } catch (DataIntegrityViolationException e) {
            log.error("Duplicated data", e);
            throw new ResponseStatusException(CONFLICT, getDuplicatedDataErrorMessage(e));
        } catch (Exception e) {
            log.error("Error creating user", e);
            throw new ResponseStatusException(INTERNAL_SERVER_ERROR, "Error creating user");
        }
    }

    @Override
    public void verifyUserEmail(VerifyEmailRequest verifyEmailRequest) {
        getUserByEmail(verifyEmailRequest.email())
                .ifPresentOrElse(
                        user -> {
                            validateOtp(verifyEmailRequest, user);
                            user.activate();
                            userRepository.save(user);
                        },
                        () -> {
                            throw new ResponseStatusException(
                                    NOT_FOUND, "Email does not exist"
                            );
                        }
                );
    }

    @Override
    public void resendVeritifactionCode(ResendVerificationCodeRequest request) {
        getUserByEmail(request.email())
                .ifPresentOrElse(
                        user -> createAndSendOtp(request.idempotencyKey(), request.applicationName(), user),
                        () -> { throw new ResponseStatusException(NOT_FOUND, "Email does not exists"); }
                );
    }

    private void createAndSendOtp(String idempotencyKey, String applicationName, User user) {
        OTP otp = otpService.createOtp(EMAIL_VERITIFACTION, user);
        Profile profile = user.getProfile();
        notificationService.sendEmail(profile.getEmail(), idempotencyKey, otp.code, otp.expirationMinutes, applicationName, profile.getFirstName());
    }

    private void validateOtp(VerifyEmailRequest verifyEmailRequest, User user) {
        otpService.validateOtp(verifyEmailRequest.code(), user);
    }

    private Optional<User> getUserByEmail(String email) {
        return userRepository.findByProfile_email(email);
    }

    private User createAndSaveUser(CreateUserRequest createUserRequest) {
        return userRepository.saveAndFlush(
                new User(
                        createUserRequest.username(),
                        passwordEncoder.encode(createUserRequest.password()),
                        new Profile(createUserRequest.firstName(), createUserRequest.lastName(), createUserRequest.email())
                )
        );
    }

    private static String getDuplicatedDataErrorMessage(DataIntegrityViolationException e) {
        String duplicated = e.getLocalizedMessage().contains("uk_profiles_email") ? "Email" : "Username";
        return duplicated.concat(" already exists");
    }

    private static void validatePasswords(CreateUserRequest createUserRequest) {
        if (!createUserRequest.password().equals(createUserRequest.repeatedPassword())) {
            throw new ResponseStatusException(BAD_REQUEST, "Passwords are not equals");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository
                .findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "username does not exists"));
    }
}
