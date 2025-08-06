package com.examly.springapp.model;

import javax.persistence.*;
import java.time.LocalDate;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private int quantityChanged;
    private LocalDate changeDate;
    private String changeReason;
}
