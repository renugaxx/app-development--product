package com.examly.springapp.model;
import javax.persistence.*;
import lombok.*;
import lombok.Getter;
import lombok.Setter;
@Entity 
@Data 
@NoArgsConstructor 
@Getter
@Setter
@AllArgsConstructor
public class Categories {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique=true, nullable=false)
    private String name;
    
}
