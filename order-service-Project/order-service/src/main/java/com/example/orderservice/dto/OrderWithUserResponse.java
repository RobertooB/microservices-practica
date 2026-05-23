package com.example.orderservice.dto;

import com.example.orderservice.model.Order;

// Respuesta enriquecida que combina los datos del pedido con los datos del usuario.
// Se devuelve al crear un pedido para confirmar tanto el pedido como el usuario asociado.
public class OrderWithUserResponse {
    private Order order;
    private UserResponse user;

    public OrderWithUserResponse(Order order, UserResponse user) {
        this.order = order;
        this.user = user;
    }

    public Order getOrder() { return order; }
    public UserResponse getUser() { return user; }
}
