package com.example.orderservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Entidad JPA que representa un pedido en la base de datos.
// Guarda una referencia al usuario mediante userId (no un objeto User directamente,
// ya que el usuario vive en otro microservicio).
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Solo guardamos el ID del usuario; para obtener sus datos completos
    // hay que consultar al user-service via REST
    private Long userId;

    private String product;
    private Integer quantity;
    private Double totalPrice;

    // El estado se guarda como texto en la BD (PENDING, CONFIRMED, etc.)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime createdAt;

    // Estados posibles del pedido a lo largo de su ciclo de vida
    public enum OrderStatus {
        PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    }

    // Constructor vacío requerido por JPA
    public Order() {}

    // Al crear un pedido, el estado inicial siempre es PENDING y se registra la fecha/hora
    public Order(Long userId, String product, Integer quantity, Double totalPrice) {
        this.userId = userId;
        this.product = product;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
