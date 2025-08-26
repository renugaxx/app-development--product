package com.examly.springapp.controller;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController 

@RequestMapping("/users")
public class Usercontroller {
    @Autowired private UserService userService;

    @GetMapping("/all")
    public List<User> getAll() { return userService.getAllUsers(); }
     @PostMapping("/add")
     public User add(@RequestBody User u) {
    return userService.addUser(u);
}

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) { return userService.getUserById(id); }

    @PutMapping("/update/{id}")
    public User update(@PathVariable Long id, @RequestBody User u) {
        return userService.updateUser(id, u);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
