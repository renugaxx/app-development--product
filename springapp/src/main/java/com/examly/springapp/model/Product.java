package com.examly.springapp.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Data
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
}
