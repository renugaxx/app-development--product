// src/main/java/com/examly/springapp/controller/ProductSearchController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products/search")
@RequiredArgsConstructor
public class ProductSearchController {
    private final ProductRepo repo;

    @GetMapping
    public List<Product> search(
            @RequestParam(required=false) Long categoryId,
            @RequestParam(required=false) Long supplierId,
            @RequestParam(required=false) Double minPrice,
            @RequestParam(required=false) Double maxPrice,
            @RequestParam(required=false) String q
    ){
        List<Product> all = repo.findAll();
        return all.stream().filter(p ->
        (categoryId == null || (p.getCategory() != null && p.getCategory().getId().equals(categoryId))) &&
        (supplierId == null || (p.getSupplier() != null && p.getSupplier().getId().equals(supplierId))) &&
        (minPrice == null || p.getPrice() >= minPrice) &&
        (maxPrice == null || p.getPrice() <= maxPrice) &&
        (q == null || q.isEmpty() || 
           (p.getProductName() + " " + p.getDescription()).toLowerCase().contains(q.toLowerCase()))
).collect(Collectors.toList());
    }
}
