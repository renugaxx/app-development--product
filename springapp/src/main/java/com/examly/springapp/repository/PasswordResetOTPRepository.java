package com.examly.springapp.repository;

import com.examly.springapp.model.PasswordResetOTP;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetOTPRepository extends JpaRepository<PasswordResetOTP, Long> {
    Optional<PasswordResetOTP> findTopByEmailOrderByIdDesc(String email);
    void deleteByEmail(String email);
}