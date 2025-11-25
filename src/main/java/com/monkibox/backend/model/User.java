package com.monkibox.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "app_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) // Evita que dos personas se registren con el mismo correo
    private String email;

    private String password;

    private String role; // "ADMIN" o "USER"
}