// // package com.examly.springapp.service;

// // import com.examly.springapp.model.Inventory;
// // import com.examly.springapp.repository.InventoryRepo;
// // import com.examly.springapp.repository.NotificationRepo;
// // import com.examly.springapp.model.Notification;
// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.stereotype.Service;

// // import java.util.List;
// // @Service
// // public class InventoryService {

// //     @Autowired
// //     private InventoryRepo inventoryRepo;

// //     public Inventory addInventory(Inventory inventory) {
// //         return inventoryRepo.save(inventory);
// //     }

// //     public List<Inventory> getAllInventories() {
// //         return inventoryRepo.findAll();
// //     }

// //     public Inventory getInventory(Long id) {
// //         return inventoryRepo.findById(id).orElse(null);
// //     }

// //     public Inventory updateInventory(Long id, Inventory inventory) {
// //         return inventoryRepo.save(inventory);
// //     }

// //     public String deleteInventory(Long id) {
// //         inventoryRepo.deleteById(id);
// //         return "Deleted successfully";
// //     }
// //     private void checkLowStock(Inventory inv) {
// //         if (inv.getStockLevel() <= inv.getMinStockLevel()) {
// //             NotificationRepo.save(new Notification(
// //                 null, // ID will be auto-generated
// //                 "LOW_STOCK",
// //                 "Low stock: " + inv.getProduct().getProductName(),
// //                 null,
// //                 false
// //             ));
// //         }
// // }

// package com.examly.springapp.service;

// import com.examly.springapp.model.Inventory;
// import com.examly.springapp.model.Notification;
// import com.examly.springapp.repository.InventoryRepo;
// import com.examly.springapp.repository.NotificationRepo;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.time.LocalDateTime;
// import java.util.List;

// @Service
// public class InventoryService {

//     @Autowired
//     private InventoryRepo inventoryRepo;

//     @Autowired
//     private NotificationRepo notificationRepo;

//     public Inventory addInventory(Inventory inventory) {
//         Inventory savedInventory = inventoryRepo.save(inventory);
//         checkLowStock(savedInventory);
//         return savedInventory;
//     }

//     public List<Inventory> getAllInventories() {
//         return inventoryRepo.findAll();
//     }

//     public Inventory getInventory(Long id) {
//         return inventoryRepo.findById(id).orElse(null);
//     }

//     public Inventory updateInventory(Long id, Inventory inventory) {
//         Inventory updatedInventory = inventoryRepo.save(inventory);
//         checkLowStock(updatedInventory);
//         return updatedInventory;
//     }

//     public String deleteInventory(Long id) {
//         inventoryRepo.deleteById(id);
//         return "Deleted successfully";
//     }

//     // Low stock check
//     private void checkLowStock(Inventory inv) {
//         if (inv.getStockLevel() <= inv.getMinStockLevel()) {
//             Notification notification = new Notification(
//                 null, // id auto-generated
//                 "LOW_STOCK",
//                 "Low stock: " + inv.getProduct().getProductName(),
//                 LocalDateTime.now(),
//                 false
//             );
//             notificationRepo.save(notification);
//         }
//     }
// }
package com.examly.springapp.service;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.model.Notification;
import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.repository.InventoryRepo;
import com.examly.springapp.repository.NotificationRepo;
import com.examly.springapp.repository.InventoryHistoryRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private NotificationRepo notificationRepo;

    @Autowired
    private InventoryHistoryRepo historyRepo;

    // Add inventory and check stock
    public Inventory addInventory(Inventory inventory) {
        Inventory savedInventory = inventoryRepo.save(inventory);
        saveHistory(savedInventory, "ADD");
        checkLowStock(savedInventory);
        return savedInventory;
    }

    // Get all inventories
    public List<Inventory> getAllInventories() {
        return inventoryRepo.findAll();
    }

    // Get single inventory by id
    public Inventory getInventory(Long id) {
        return inventoryRepo.findById(id).orElse(null);
    }

    // Update inventory
    public Inventory updateInventory(Long id, Inventory inventory) {
        // Ensure the inventory exists
        Inventory existing = inventoryRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        // Keep same id
        inventory.setId(id);
        Inventory updatedInventory = inventoryRepo.save(inventory);

        // Save history
        saveHistory(updatedInventory, "UPDATE");

        // Check for low stock
        checkLowStock(updatedInventory);

        return updatedInventory;
    }

    // Delete inventory
    public String deleteInventory(Long id) {
        Inventory existing = inventoryRepo.findById(id).orElse(null);
        if (existing != null) {
            inventoryRepo.deleteById(id);
            saveHistory(existing, "DELETE");
        }
        return "Deleted successfully";
    }

    // Helper: Save inventory history record
    private void saveHistory(Inventory inventory, String action) {
        InventoryHistory history = new InventoryHistory();
        history.setProductId(inventory.getProduct().getProductId());
        history.setStockLevel(inventory.getStockLevel());
        history.setAction(action); // e.g., ADD, UPDATE, DELETE
        history.setChangedBy("system"); // later replace with logged-in user
        history.setChangedAt(LocalDateTime.now());
        historyRepo.save(history);
    }

    // Helper: Check low stock and create notification
    private void checkLowStock(Inventory inv) {
        if (inv.getStockLevel() <= inv.getMinStockLevel()) {
            Notification notification = new Notification(
                null,
                "LOW_STOCK",
                "Low stock: " + inv.getProduct().getProductName(),
                LocalDateTime.now(),
                false
            );
            notificationRepo.save(notification);
        }
    }
}

