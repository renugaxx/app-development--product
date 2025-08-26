package com.examly.springapp.model;
import javax.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int stockLevel;
    private int minStockLevel;
    @OneToOne
    @JoinColumn(name = "product_id", referencedColumnName = "productId", unique = true)
    private Product product;

    
}
