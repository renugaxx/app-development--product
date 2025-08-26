package com.examly.springapp.controller;

import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.repository.InventoryHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private InventoryHistoryRepo historyRepo;

    // Get all inventory history records
    @GetMapping("/history")
    public List<InventoryHistory> getAllHistory() {
        return historyRepo.findAll();
    }

    // Get history for a specific product
    @GetMapping("/history/{productId}")
    public List<InventoryHistory> getHistoryByProduct(@PathVariable Long productId) {
        return historyRepo.findAll()
                          .stream()
                          .filter(h -> h.getProductId().equals(productId))
                          .toList();
    }
}
