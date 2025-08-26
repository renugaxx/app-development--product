package com.examly.springapp.controller;

import com.examly.springapp.service.PasswordResetService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class PasswordResetController {
    private final PasswordResetService svc;

    @PostMapping("/forgot")
    public ResponseEntity<?> forgot(@RequestBody EmailDTO dto) {
        svc.requestReset(dto.getEmail());
        return ResponseEntity.ok("OTP sent (check server logs for now)");
    }
    @PostMapping("/reset")
    public ResponseEntity<?> reset(@RequestBody ResetDTO dto) {
        svc.confirmReset(dto.getEmail(), dto.getOtp(), dto.getNewPassword());
        return ResponseEntity.ok("Password updated");
    }

    @Data static class EmailDTO { private String email; }
    @Data static class ResetDTO { private String email; private String otp; private String newPassword; }
}