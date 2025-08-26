// src/main/java/com/examly/springapp/controller/InventoryDashboardController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.repository.InventoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/inventory/dashboard")
@RequiredArgsConstructor
public class InventoryDashboardController {
    private final InventoryRepo repo;

    @GetMapping
    public Map<String,Object> stats(){
        List<Inventory> all = repo.findAll();
        var low = all.stream().filter(i->i.getStockLevel()<i.getMinStockLevel()).toList();
        var out = all.stream().filter(i->i.getStockLevel()==0).toList();
        var over = all.stream().filter(i->i.getStockLevel()> (i.getMinStockLevel()*4)).toList();
        Map<String,Object> m = new HashMap<>();
        m.put("totalItems", all.size());
        m.put("lowStock", low);
        m.put("outOfStock", out);
        m.put("overstock", over);
        return m;
    }
}
