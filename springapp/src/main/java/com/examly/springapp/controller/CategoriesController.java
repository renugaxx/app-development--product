package com.examly.springapp.controller;
import com.examly.springapp.model.Categories;
import com.examly.springapp.service.CategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController 
@RequestMapping("/categories")
public class CategoriesController {
    @Autowired private CategoriesService service;

    @PostMapping("/add")
    public Categories add(@RequestBody Categories c) { return service.createCategory(c); }

    @GetMapping
    public List<Categories> all() { return service.getAllCategories(); }

    @GetMapping("/{id}")
    public Categories getOne(@PathVariable Long id) { return service.getCategoryById(id); }

    @PutMapping("/update/{id}")
    public Categories update(@PathVariable Long id, @RequestBody Categories c) {
        return service.updateCategory(id, c);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteCategory(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
