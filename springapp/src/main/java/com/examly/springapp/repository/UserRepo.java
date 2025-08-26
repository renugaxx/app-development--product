package com.examly.springapp.repository;
import com.examly.springapp.model.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
     Optional<User> findByUsernameAndRole(String username, String role);

    Optional<User> findByEmailAndRole(String email, String role);
}
