// package com.examly.springapp.model;
// import javax.persistence.*;
// import java.time.LocalDate;
// import lombok.*;
// @Entity
// @Data
// @Setter
// @Getter
// @AllArgsConstructor
// @NoArgsConstructor
// public class InventoryHistory {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//      @JoinColumn(name = "product_id")
//     private int quantityChanged;
//     private LocalDate changeDate;
//     private String changeReason;
//     // InventoryHistory.java (ensure fields)
// private Long productId;
// private int delta; // +10, -5 etc.
// private int resultingStock;
// private String performedBy; // store username/email
// private java.time.LocalDateTime at;

    

// }
package com.examly.springapp.model;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_history")
public class InventoryHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "stock_level", nullable = false)
    private int stockLevel;

    @Column(name = "action", nullable = false)
    private String action;  // e.g., ADD, UPDATE, DELETE

    @Column(name = "changed_by")
    private String changedBy; // user/system

    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(String changedBy) {
        this.changedBy = changedBy;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(LocalDateTime changedAt) {
        this.changedAt = changedAt;
    }
}
