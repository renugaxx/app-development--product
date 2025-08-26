package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UserRepo userRepo;

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProfileDTO dto){
        User u = userRepo.findById(id).orElseThrow(()->new RuntimeException("Not found"));
        u.setName(dto.getName()); u.setPhone(dto.getPhone()); u.setAddress(dto.getAddress());
        userRepo.save(u);
        return ResponseEntity.ok(u);
    }

    @PostMapping("/{id}/avatar")
    public ResponseEntity<?> uploadAvatar(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws Exception {
        User u = userRepo.findById(id).orElseThrow(()->new RuntimeException("Not found"));
        File dir = new File("uploads/avatars"); dir.mkdirs();
        String path = "uploads/avatars/" + id + "_" + file.getOriginalFilename();
        file.transferTo(new File(path));
        u.setAvatarPath(path);
        userRepo.save(u);
        return ResponseEntity.ok("Uploaded");
    }

    @Data static class ProfileDTO { private String name; private String phone; private String address; }
}