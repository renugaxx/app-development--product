package com.examly.springapp.service;

import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.repository.InventoryHistoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryHistoryService {

    @Autowired
    private InventoryHistoryRepo repository;

    public InventoryHistory create(InventoryHistory history) {
        history.setTimestamp(java.time.LocalDateTime.now());
        return repository.save(history);
    }

    public List<InventoryHistory> getAll() {
        return repository.findAll();
    }

    public InventoryHistory getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
