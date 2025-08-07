package com.examly.springapp.model;
import javax.persistence.*;
import lombok.*;
@Entity
@Data 
@NoArgsConstructor 
@AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String email;
    private String passwordHash;
    private String role;
    private String name;
}
