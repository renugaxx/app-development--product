package com.examly.springapp.service;

import com.examly.springapp.model.PasswordResetOTP;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.PasswordResetOTPRepository;
import com.examly.springapp.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UserRepo userRepo;
    private final PasswordResetOTPRepository otpRepo;
    private final AuthUtilService util;
    private final BCryptPasswordEncoder passwordEncoder;

    // Step 1: Generate and save OTP
    public void requestReset(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No user with email: " + email));

        String otp = util.generateOtp();
        otpRepo.deleteByEmail(email); // clear any old OTP
        otpRepo.save(new PasswordResetOTP(null, email, otp, util.otpExpiry()));

        // Simulate sending OTP (replace with SMTP later)
        System.out.println("OTP for " + email + " = " + otp);
    }

    // Step 2: Verify OTP and reset password
    public void confirmReset(String email, String otp, String newPasswordPlain) {
        PasswordResetOTP pr = otpRepo.findTopByEmailOrderByIdDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not requested"));

        if (!pr.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (pr.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        User u = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No user with email: " + email));

        // Hash and save the new password
        u.setPasswordHash(passwordEncoder.encode(newPasswordPlain));
        userRepo.save(u);

        // Clear OTP
        otpRepo.deleteByEmail(email);
    }
}
