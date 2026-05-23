package com.example.orderservice.service;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.dto.OrderDTO;
import com.example.orderservice.dto.OrderWithUserResponse;
import com.example.orderservice.dto.UserResponse;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica de negocio del microservicio de pedidos.
// Coordina el repositorio local y el cliente del user-service para procesar las operaciones.
@Service
public class OrderService {

    private final OrderRepository orderRepository;

    // UserClient permite consultar datos de usuarios en el otro microservicio
    private final UserClient userClient;

    public OrderService(OrderRepository orderRepository, UserClient userClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
    }

    // Retorna todos los pedidos sin validar usuarios (consulta solo local)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Busca un pedido por ID; lanza excepción si no existe
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
    }

    // Verifica primero que el usuario exista en user-service antes de buscar sus pedidos
    public List<Order> getOrdersByUser(Long userId) {
        if (!userClient.userExists(userId)) {
            throw new RuntimeException("Usuario no encontrado con id: " + userId);
        }
        return orderRepository.findByUserId(userId);
    }

    // Flujo de creación de pedido:
    // 1. Consulta user-service para validar que el usuario existe
    // 2. Crea y guarda el pedido en la BD local
    // 3. Retorna el pedido junto con los datos del usuario (respuesta enriquecida)
    public OrderWithUserResponse createOrder(OrderDTO dto) {
        UserResponse user = userClient.getUserById(dto.getUserId());
        if (user == null) {
            throw new RuntimeException("Usuario no encontrado con id: " + dto.getUserId());
        }
        Order order = new Order(dto.getUserId(), dto.getProduct(), dto.getQuantity(), dto.getTotalPrice());
        Order saved = orderRepository.save(order);
        return new OrderWithUserResponse(saved, user);
    }

    // Cambia el estado del pedido; valueOf convierte el String al enum OrderStatus
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
        return orderRepository.save(order);
    }

    // Elimina el pedido si existe
    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepository.delete(order);
    }
}
