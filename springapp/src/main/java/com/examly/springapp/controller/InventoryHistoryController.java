package com.examly.springapp.controller;

import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.service.InventoryHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/inventoryHistory")
public class InventoryHistoryController {

    @Autowired
    private InventoryHistoryService historyService;

    @PostMapping("/add")
    public InventoryHistory add(@RequestBody InventoryHistory history) {
        return historyService.addInventoryHistory(history);
    }

    @GetMapping("/all")
    public List<InventoryHistory> getAll() {
        return historyService.getAll();
    }

    @GetMapping("/{id}")
    public InventoryHistory get(@PathVariable Long id) {
        return historyService.get(id);
    }

    @PutMapping("/update/{id}")
    public InventoryHistory update(@PathVariable Long id, @RequestBody InventoryHistory history) {
        return historyService.update(id, history);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return historyService.delete(id);
    }
}
