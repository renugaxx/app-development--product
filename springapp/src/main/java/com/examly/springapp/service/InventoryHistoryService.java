package com.examly.springapp.service;

import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.repository.InventoryHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryHistoryService {

    @Autowired
    private InventoryHistoryRepo inventoryHistoryRepo;

    public InventoryHistory addInventoryHistory(InventoryHistory history) {
        return inventoryHistoryRepo.save(history);
    }

    public List<InventoryHistory> getAll() {
        return inventoryHistoryRepo.findAll();
    }

    public InventoryHistory get(Long id) {
        return inventoryHistoryRepo.findById(id).orElse(null);
    }

    public InventoryHistory update(Long id, InventoryHistory history) {
        // history.setId(id);
        return inventoryHistoryRepo.save(history);
    }

    public String delete(Long id) {
        inventoryHistoryRepo.deleteById(id);
        return "Deleted successfully";
    }
}
