package com.ajaysarwade.service;

public interface OtpService {

    void sendOtp(String email) throws Exception;
    boolean verifyOtp(String email, String otp);
}
