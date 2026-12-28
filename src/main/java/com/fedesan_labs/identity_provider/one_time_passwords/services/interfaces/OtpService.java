package com.fedesan_labs.identity_provider.one_time_passwords.services.interfaces;

import com.fedesan_labs.identity_provider.one_time_passwords.data.dtos.OTP;
import com.fedesan_labs.identity_provider.one_time_passwords.data.models.OneTimePasswordPurpose;
import com.fedesan_labs.identity_provider.users.data.models.User;

public interface OtpService {
    OTP createOtp(OneTimePasswordPurpose purpose, User user);
    void validateOtp(String otp, User user);
}
