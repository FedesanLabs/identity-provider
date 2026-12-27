package com.fedesan_labs.identity_provider.one_time_passwords.data.dtos;

public class OTP {
    public String code;
    public long expirationMinutes;

    public OTP(String code, long expirationMinutes) {
        this.code = code;
        this.expirationMinutes = expirationMinutes;
    }
}
