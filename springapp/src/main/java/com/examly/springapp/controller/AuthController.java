package com.examly.springapp.controller;
import com.examly.springapp.DTO.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import com.examly.springapp.service.AuthUtilService;
import com.examly.springapp.service.JwtService;
import com.examly.springapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // frontend
public class AuthController {


    private final UserService userService;
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final AuthUtilService authUtilService;

     @PostMapping("/login")
public ResponseEntity<User> login(@RequestBody LoginDTO dto) {
    User user = userService.findByUsernameOrEmailAndRole(dto.getUsernameOrEmail(), dto.getRole());
    if (user != null && user.getPasswordHash().equals(dto.getPassword())) {
        return ResponseEntity.ok(user);
    }
    return ResponseEntity.status(401).build();
}
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User newUser) {
        if (userRepo.findByEmail(newUser.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        userRepo.save(newUser);
        return ResponseEntity.ok("Signup successful");
    }

    @GetMapping("/otp")
    public ResponseEntity<?> getOtp() {
        String otp = authUtilService.generateOtp();
        return ResponseEntity.ok("Your OTP: " + otp);
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestParam String token, @RequestParam String username) {
        boolean isValid = jwtService.validateToken(token, username);
        if (isValid) {
            return ResponseEntity.ok("Valid token for: " + username);
        }
        return ResponseEntity.status(401).body("Invalid or expired token");
    }
}
