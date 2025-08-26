package com.examly.springapp.model;
import lombok.*;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.time.LocalDateTime;

@Getter 
@Setter 
@NoArgsConstructor @AllArgsConstructor
@Entity
public class PasswordResetOTP {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String email;

    @Column(nullable=false, length=6)
    private String otp; // 6-digit

    @Column(nullable=false)
    private LocalDateTime expiresAt; // now + 10 minutes
}
