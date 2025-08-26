package com.examly.springapp.model;
import javax.persistence.*;
import lombok.*;
@Entity
@Data 
@Getter
@Setter
@NoArgsConstructor 
@AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String email;
    private String passwordHash;
    private String password;
    private String role;
    private String name;
    public String getPassword(){
        return password;
    }
	private String phone;
    private String address;
    private String avatarPath;
   
}
