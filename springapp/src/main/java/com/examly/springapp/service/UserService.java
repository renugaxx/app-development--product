package com.examly.springapp.service;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    @Autowired private UserRepo userRepo;

    public User addUser(User u) { 
        return userRepo.save(u); 
    }
    public List<User> getAllUsers() { 
        return userRepo.findAll();
    }
    public User getUserById(Long id) {
         return userRepo.findById(id).orElse(null); 
        }
    public User updateUser(Long id, User u) { 
        u.setUserId(id); return userRepo.save(u); 
    }
    public void deleteUser(Long id) { 
        userRepo.deleteById(id); 
    }
}
