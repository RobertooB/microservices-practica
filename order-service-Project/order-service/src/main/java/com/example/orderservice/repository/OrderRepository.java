package com.example.orderservice.repository;

import com.example.orderservice.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositorio para acceder a la tabla de pedidos.
// JpaRepository provee los métodos CRUD básicos sin necesidad de escribir SQL.
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Spring genera: SELECT * FROM orders WHERE user_id = ?
    // Permite obtener todos los pedidos de un usuario específico
    List<Order> findByUserId(Long userId);
}
