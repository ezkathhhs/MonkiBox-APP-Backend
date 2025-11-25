package com.monkibox.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Data;

@Entity // Esto le dice a Spring que cree una tabla "Product"
@Data   // Lombok genera getters, setters y toString automáticamente
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private Integer stock;

    @Column(length = 1000)
    private String description;

    @Column(length = 500)
    private String imageUrl;
}