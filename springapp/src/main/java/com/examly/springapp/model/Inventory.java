package com.examly.springapp.model;

import javax.persistence.*;

import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_id", nullable = false, unique = true)
    private Long productId;

    @Column(name = "stock_level", nullable = false)
    private int stockLevel;

    @Column(name = "min_stock_level", nullable = false)
    private int minStockLevel;
}
