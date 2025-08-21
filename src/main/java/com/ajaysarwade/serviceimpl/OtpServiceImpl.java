package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.service.OtpService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OtpServiceImpl implements OtpService {

    private final Map<String, OtpData> otpStorage = new HashMap<>();
    private static final long OTP_EXPIRATION_TIME_MILLIS = 5 * 60 * 1000; // 5 minutes

    @Override
    public void sendOtp(String email) throws Exception {
        String otp = generateOtp();
        otpStorage.put(email, new OtpData(otp, System.currentTimeMillis()));

        // Simulate sending OTP
        System.out.println("Sending OTP " + otp + " to " + email);
    }

    @Override
    public boolean verifyOtp(String email, String otp) {
        OtpData otpData = otpStorage.get(email);
        if (otpData == null) return false;

        long currentTime = System.currentTimeMillis();
        if ((currentTime - otpData.generatedAt) > OTP_EXPIRATION_TIME_MILLIS) {
            otpStorage.remove(email); // Remove expired OTP
            return false;
        }

        return otpData.otp.equals(otp);
    }

    private String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000); // 6-digit OTP
    }

    private static class OtpData {
        String otp;
        long generatedAt;

        OtpData(String otp, long generatedAt) {
            this.otp = otp;
            this.generatedAt = generatedAt;
        }
    }
}
