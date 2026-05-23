package com.example.userservice.service;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa de lógica de negocio. El controlador no accede al repositorio directamente,
// sino que delega todo en esta clase. Así se mantiene el código organizado.
@Service
public class UserService {

    // Spring inyecta el repositorio automáticamente (inyección de dependencias por constructor)
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Retorna todos los usuarios de la base de datos
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Busca por ID; si no existe lanza una excepción que el GlobalExceptionHandler captura
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    // Verifica que no exista otro usuario con el mismo email antes de guardar
    public User createUser(UserDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Ya existe un usuario con el email: " + dto.getEmail());
        }
        User user = new User(dto.getName(), dto.getEmail(), dto.getPhone());
        return userRepository.save(user);
    }

    // Actualiza los campos del usuario existente y lo guarda
    public User updateUser(Long id, UserDTO dto) {
        User user = getUserById(id); // reutiliza la validación de existencia
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        return userRepository.save(user);
    }

    // Elimina el usuario si existe; si no, getUserById lanza la excepción
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}
