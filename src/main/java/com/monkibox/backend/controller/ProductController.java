package com.monkibox.backend.controller;

import com.monkibox.backend.model.Product;
import com.monkibox.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // La URL base será http://.../api/products
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 1. Obtener todos los productos (GET)
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Crear un producto (POST)
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // 3. Obtener detalle (GET /{id})
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productRepository.findById(id).orElse(null);
    }
}