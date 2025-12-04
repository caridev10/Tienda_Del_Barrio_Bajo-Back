package com.example.Back_TDBB.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Back_TDBB.model.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmailAndPassword(String email, String password);

    // Buscar por email para comparar la contraseña en servicio (más flexible)
    Optional<User> findByEmail(String email);
}