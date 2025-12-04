package com.example.Back_TDBB.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.Back_TDBB.model.dto.RegisterRequest;
import com.example.Back_TDBB.model.dto.UserRequest;
import com.example.Back_TDBB.model.entities.Role;
import com.example.Back_TDBB.model.entities.User;
import com.example.Back_TDBB.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ------------------------------------
    // REGISTRO DESDE AUTHCONTROLLER
    // ------------------------------------
    @Override
    public User register(RegisterRequest request) {
        String name = request.getName() == null ? "" : request.getName().trim();
        String email = request.getEmail() == null ? "" : request.getEmail().trim();
        String password = request.getPassword() == null ? "" : request.getPassword().trim();

        logger.info("Register attempt: name={} email={}", name, email);

        if (email.isEmpty() || password.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("Faltan datos obligatorios: name, email o password");
        }

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);
        u.setRole(Role.CLIENTE); // por defecto cliente
        User saved = userRepository.save(u);
        logger.info("User registered with id={} email={}", saved.getId(), saved.getEmail());
        return saved;
    }

    // ------------------------------------
    // LOGIN
    // ------------------------------------
    @Override
    public Optional<User> login(String email, String password) {
        if (email == null || password == null) {
            logger.info("Login attempt with null email or password");
            return Optional.empty();
        }
        String e = email.trim();
        String p = password.trim();
        logger.info("Login attempt for email={}", e);
        Optional<User> userOpt = userRepository.findByEmail(e);
        if (userOpt.isEmpty()) {
            logger.info("No user found with email={}", e);
            return Optional.empty();
        }
        User u = userOpt.get();
        String stored = u.getPassword() == null ? "" : u.getPassword().trim();
        boolean ok = stored.equals(p);
        logger.info("Password match for email={} : {}", e, ok);
        return ok ? Optional.of(u) : Optional.empty();
    }

    // ------------------------------------
    // LISTAR TODOS
    // ------------------------------------
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // ------------------------------------
    // BUSCAR POR ID
    // ------------------------------------
    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    // ------------------------------------
    // ACTUALIZAR USUARIO
    // ------------------------------------
    @Override
    public User update(Long id, UserRequest request) {
        return userRepository.findById(id).map(u -> {
            u.setName(request.getName());
            u.setEmail(request.getEmail());
            u.setPassword(request.getPassword());
            u.setRole(request.getRole());
            return userRepository.save(u);
        }).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    // ------------------------------------
    // ELIMINAR
    // ------------------------------------
    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    // ------------------------------------
    // GUARDAR DIRECTO PARA ADMIN HARDCODEADO
    // ------------------------------------
    @Override
    public User save(User user) {
        return userRepository.save(user);
    }
}