package com.examly.springapp.repository;

import com.examly.springapp.model.InventoryHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryHistoryRepo extends JpaRepository<InventoryHistory, Long> {
}
