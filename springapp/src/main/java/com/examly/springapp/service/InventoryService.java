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

    public Inventory addInventory(Inventory inventory) {
        return inventoryRepo.save(inventory);
    }

    public List<Inventory> getAllInventories() {
        return inventoryRepo.findAll();
    }

    public Inventory getInventory(Long id) {
        return inventoryRepo.findById(id).orElse(null);
    }

    public Inventory updateInventory(Long id, Inventory inventory) {
        inventory.setId(id);
        return inventoryRepo.save(inventory);
    }

    public String deleteInventory(Long id) {
        inventoryRepo.deleteById(id);
        return "Deleted successfully";
    }
}
