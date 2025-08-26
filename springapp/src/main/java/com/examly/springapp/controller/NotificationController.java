// src/main/java/com/examly/springapp/controller/NotificationController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Notification;
import com.examly.springapp.repository.NotificationRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/notifications") @RequiredArgsConstructor
public class NotificationController {
    private final NotificationRepo repo;

    @GetMapping public List<Notification> list(){ return repo.findAll(); }
    @PostMapping("/{id}/read") public ResponseEntity<?> read(@PathVariable Long id){
        var n = repo.findById(id).orElseThrow();
        n.setReadFlag(true); repo.save(n);
        return ResponseEntity.ok("ok");
    }
}
