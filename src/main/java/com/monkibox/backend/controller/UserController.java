package com.monkibox.backend.controller;

import com.monkibox.backend.model.User;
import com.monkibox.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 1. Registrar Usuario (POST /api/users/register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("El correo ya existe");
        }
        // Por defecto, todos son USER. Tú puedes cambiarlo manualmente en la BD a ADMIN si quieres.
        if (user.getRole() == null) {
            user.setRole("USER");
        }
        return ResponseEntity.ok(userRepository.save(user));
    }

    // 2. Login (POST /api/users/login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(loginRequest.getPassword())) {
                return ResponseEntity.ok(user); // Contraseña correcta, devolvemos el usuario
            }
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }

    // 3. Listar Usuarios (Para tu panel de Admin)
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}