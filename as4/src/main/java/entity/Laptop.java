package com.example.as4;

import jakarta.persistence.*;
import lombok.*;

@entity
@Table(name = "laptops")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private Double price;
    private Integer ram;
    private String processor;
}