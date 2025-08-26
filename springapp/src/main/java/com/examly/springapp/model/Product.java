package com.examly.springapp.model;
import javax.persistence.*;
import lombok.*;

@Entity
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private String productCategory;
    private String supplierPhone;
    private String manufactureDate;
    private String productType;
    private String lastSuppliedTo;
     private Integer productQuantity;
    @ElementCollection private java.util.List<String> imagePaths; // stored file paths
     @ElementCollection private java.util.List<String> variants;   // e.g., "Size:M", "Color:Red", ...
     private String qrCodePath; 
     private Double price;
     
     
     
    // Relationships
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Categories category;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    private String description;
    private Integer stock;
}
