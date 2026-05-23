package com.example.userservice.config;

import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Carga datos de prueba en la base de datos al arrancar la aplicación.
// Útil para desarrollo: al iniciar ya hay usuarios disponibles para probar los endpoints.
// Como la BD es H2 en memoria, estos datos se pierden al apagar el servicio.
@Configuration
public class DataInitializer {

    // CommandLineRunner se ejecuta automáticamente después de que Spring Boot termina de inicializarse
    @Bean
    CommandLineRunner initData(UserRepository repo) {
        return args -> {
            repo.save(new User("Roberto Obregon", "rob@unibe.com", "0991234567"));
            repo.save(new User("Camila Maldonado", "cam@unibe.com", "0997654321"));
            repo.save(new User("María mari", "test@unibe.com", "0993456789"));
        };
    }
}
