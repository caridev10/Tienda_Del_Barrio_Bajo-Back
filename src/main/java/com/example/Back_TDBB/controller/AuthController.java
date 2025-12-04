package com.example.Back_TDBB.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Back_TDBB.model.dto.LoginRequest;
import com.example.Back_TDBB.model.dto.LoginResponse;
import com.example.Back_TDBB.model.dto.RegisterRequest;
import com.example.Back_TDBB.model.dto.UserRequest;
import com.example.Back_TDBB.model.entities.User;
import com.example.Back_TDBB.service.UserService;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = { "http://localhost:5173", "http://localhost:8080", "http://localhost:8081" })
public class AuthController {

    private final UserService users;

    public AuthController(UserService users) {
        this.users = users;
    }

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    return users.login(request.getEmail(), request.getPassword())
        .map(u -> new LoginResponse(u.getId(), u.getName(), u.getEmail(), u.getRole()))
        .<ResponseEntity<?>>map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.status(401).body("Credenciales inválidas"));
}

@PostMapping("/register")
public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
    try {
        User u = users.register(request);
        return ResponseEntity.ok(
            new LoginResponse(u.getId(), u.getName(), u.getEmail(), u.getRole())
        );
    } catch (Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}

@PutMapping("/profile")
public ResponseEntity<?> updateProfile(@RequestBody UserRequest request) {
    try {
        if (request.getName() == null || request.getEmail() == null) {
            return ResponseEntity.badRequest().body("Faltan campos requeridos: name, email");
        }
        // In a real app, you'd get the user ID from JWT token
        // For now, return the data structure; the frontend will manage the update
        LoginResponse response = new LoginResponse(0L, request.getName(), request.getEmail(), null, request.getAvatar());
        return ResponseEntity.ok(response);
    } catch (Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
}
