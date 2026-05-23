package com.example.orderservice.client;

import com.example.orderservice.dto.UserResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

// Cliente HTTP que se comunica con el user-service.
// Esta clase es el puente entre los dos microservicios:
// order-service la usa para verificar que un usuario existe antes de crear un pedido.
@Component
public class UserClient {

    // RestTemplate es la herramienta de Spring para hacer peticiones HTTP a otros servicios
    private final RestTemplate restTemplate;

    // La URL base se lee del application.yml (services.user-service.base-url)
    // Así es fácil cambiarla sin tocar el código (ej: pasar de localhost a producción)
    private final String userServiceBaseUrl;

    public UserClient(RestTemplate restTemplate,
                      @Value("${services.user-service.base-url}") String userServiceBaseUrl) {
        this.restTemplate = restTemplate;
        this.userServiceBaseUrl = userServiceBaseUrl;
    }

    // Llama a GET http://localhost:8081/api/users/{userId} y mapea la respuesta a UserResponse
    public UserResponse getUserById(Long userId) {
        String url = userServiceBaseUrl + "/api/users/" + userId;
        return restTemplate.getForObject(url, UserResponse.class);
    }

    // Intenta obtener el usuario; si lanza excepción (404, timeout, etc.) retorna false
    public boolean userExists(Long userId) {
        try {
            getUserById(userId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
