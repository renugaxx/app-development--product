// src/main/java/com/examly/springapp/controller/ProductFileController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.ArrayList;


@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductFileController {
    private final ProductRepo productRepo;

    @PostMapping("/{id}/images")
    public ResponseEntity<?> uploadImages(@PathVariable Long id, @RequestParam("files") MultipartFile[] files) throws Exception {
        Product p = productRepo.findById(id).orElseThrow(()->new RuntimeException("Not found"));
        if (p.getImagePaths()==null) p.setImagePaths(new ArrayList<>());
        File dir = new File("uploads/products/"+id); dir.mkdirs();
        for (MultipartFile f: files){
            String path = "uploads/products/"+id+"/"+System.currentTimeMillis()+"_"+f.getOriginalFilename();
            f.transferTo(new File(path));
            p.getImagePaths().add(path);
        }
        productRepo.save(p);
        return ResponseEntity.ok(p.getImagePaths());
    }
}
