package com.example.Back_TDBB.service;

import java.util.List;
import java.util.Optional;

import com.example.Back_TDBB.model.dto.RegisterRequest;
import com.example.Back_TDBB.model.dto.UserRequest;
import com.example.Back_TDBB.model.entities.User;

public interface UserService {

    User register(RegisterRequest request);

    Optional<User> login(String email, String password);

    List<User> findAll();

    Optional<User> findById(Long id);

    User update(Long id, UserRequest request);

    void delete(Long id);

    // NECESARIO PARA USERCONTROLLER Y ADMIN HARDCODEADO
    User save(User user);
}