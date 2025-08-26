package com.examly.springapp.controller;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/add")
    public Inventory add(@RequestBody Inventory inventory) {
        return inventoryService.addInventory(inventory);
    }

    @GetMapping("/all")
    public List<Inventory> getAll() {
        return inventoryService.getAllInventories();
    }

    @GetMapping("/{id}")
    public Inventory get(@PathVariable Long id) {
        return inventoryService.getInventory(id);
    }

    @PutMapping("/update/{id}")
    public Inventory update(@PathVariable Long id, @RequestBody Inventory inventory) {
        return inventoryService.updateInventory(id, inventory);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return inventoryService.deleteInventory(id);
    }
}
