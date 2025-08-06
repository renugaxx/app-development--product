package com.examly.springapp.service;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.repository.InventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepo inventoryRepo;

    // CREATE
    public Inventory createInventory(Inventory inventory) {
        return inventoryRepo.save(inventory);
    }

    // READ ALL
    public List<Inventory> getAllInventory() {
        return inventoryRepo.findAll();
    }

    // READ BY ID
    public Inventory getInventory(Long id) {
        return inventoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory with ID " + id + " not found"));
    }

    // UPDATE
    public Inventory updateInventory(Long id, Inventory updatedInventory) {
        Inventory existing = inventoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory with ID " + id + " not found"));

        existing.setStockLevel(updatedInventory.getStockLevel());
        existing.setMinStockLevel(updatedInventory.getMinStockLevel());
        existing.setProductId(updatedInventory.getProductId());

        return inventoryRepo.save(existing);
    }

    // DELETE
    public void deleteInventory(Long id) {
        if (!inventoryRepo.existsById(id)) {
            throw new RuntimeException("Inventory with ID " + id + " not found");
        }
        inventoryRepo.deleteById(id);
    }
}
