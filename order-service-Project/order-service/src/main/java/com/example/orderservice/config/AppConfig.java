package com.example.orderservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// Configuración general de la aplicación.
// Define beans que Spring gestiona y puede inyectar donde sean necesarios.
@Configuration
public class AppConfig {

    // RestTemplate es el cliente HTTP que usa UserClient para llamar a user-service.
    // Al definirlo como @Bean, Spring lo crea una sola vez y lo reutiliza (singleton).
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
