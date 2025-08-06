package com.examly.springapp.controller;

import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.service.InventoryHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/inventory-history")
public class InventoryHistoryController {

    @Autowired
    private InventoryHistoryService service;

    @PostMapping("/add")
    public ResponseEntity<InventoryHistory> add(@RequestBody InventoryHistory history) {
        return ResponseEntity.ok(service.create(history));
    }

    @GetMapping
    public ResponseEntity<List<InventoryHistory>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryHistory> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
