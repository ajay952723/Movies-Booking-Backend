package com.ajaysarwade.repository;

import com.ajaysarwade.model.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationCodeRepository extends JpaRepository<VerificationCode,Long> {
    VerificationCode findByEmail(String email);

    VerificationCode findByOtp(String otp);
}
