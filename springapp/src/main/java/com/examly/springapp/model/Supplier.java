package com.examly.springapp.model;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import lombok.*;
@Entity
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contactPerson;
    private String email;
    private String phoneNumber;
     
}
