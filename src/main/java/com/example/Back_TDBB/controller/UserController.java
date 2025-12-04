package com.example.Back_TDBB.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Back_TDBB.model.dto.UserRequest;
import com.example.Back_TDBB.model.entities.User;
import com.example.Back_TDBB.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = { "http://localhost:5173", "http://localhost:8080" })
public class UserController {

    private final UserService users;

    public UserController(UserService users) {
        this.users = users;
    }

    // GET /api/users
    @GetMapping
    public List<User> list() {
        return users.findAll();
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {
        return users.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/users
@PostMapping
public ResponseEntity<?> create(@RequestBody UserRequest request) {
    try {
        User u = new User();
        u.setName(request.getName());
        u.setEmail(request.getEmail());
        u.setPassword(request.getPassword());
        u.setRole(request.getRole());

        User saved = users.save(u);
        return ResponseEntity.ok(saved);

    } catch (Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}

    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UserRequest request) {
        try {
            User updated = users.update(id, request);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        users.delete(id);
        return ResponseEntity.noContent().build();
    }
}