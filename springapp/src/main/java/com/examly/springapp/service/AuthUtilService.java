package com.examly.springapp.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthUtilService {
    private final SecureRandom random = new SecureRandom();

    // Generate a 6-digit OTP
    public String generateOtp() {
        int n = 100000 + random.nextInt(900000);
        return String.valueOf(n);
    }

    // OTP expires after 10 minutes
    public LocalDateTime otpExpiry() {
        return LocalDateTime.now().plusMinutes(10);
    }
}
