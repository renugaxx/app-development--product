// src/main/java/com/examly/springapp/model/Notification.java
package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
@Entity
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type; // LOW_STOCK, NEW_PRODUCT, etc.
    private String message;
    private LocalDateTime createdAt = LocalDateTime.now();
    private boolean readFlag = false;
}
