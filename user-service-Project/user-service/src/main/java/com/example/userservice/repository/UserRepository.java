package com.example.userservice.repository;

import com.example.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// Repositorio que maneja el acceso a la base de datos para la entidad User.
// JpaRepository ya provee métodos como findAll(), findById(), save(), delete(), etc.
// Solo es necesario definir los métodos adicionales que necesitemos.
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring genera el SQL automáticamente basándose en el nombre del método:
    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // SELECT CASE WHEN COUNT(*) > 0 THEN TRUE ELSE FALSE END FROM users WHERE email = ?
    boolean existsByEmail(String email);
}
