package com.examly.springapp.controller;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @CrossOrigin
public class ProductController {
    @Autowired private ProductService service;

    @PostMapping("/addProduct")
    public Product add(@RequestBody Product p) { return service.addProduct(p); }

    @GetMapping("/getAllProduct")
    public List<Product> getAll() { return service.getAllProducts(); }

    @GetMapping("/getProduct/{id}")
    public Product getOne(@PathVariable Long id) { return service.getProductById(id); }

    @PutMapping("/updateProduct/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p) {
        return service.updateProduct(id, p);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
