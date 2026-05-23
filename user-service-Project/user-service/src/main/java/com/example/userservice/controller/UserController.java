package com.example.userservice.controller;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador REST que expone los endpoints del microservicio de usuarios.
// @RestController = @Controller + @ResponseBody (serializa respuestas a JSON automáticamente)
// @RequestMapping define la ruta base: todos los endpoints empiezan con /api/users
@RestController
@RequestMapping("/api/users")
public class UserController {

    // El servicio contiene la lógica; el controlador solo recibe y responde peticiones
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users → lista todos los usuarios
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // GET /api/users/{id} → busca un usuario por su ID
    // @PathVariable extrae el {id} de la URL
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // POST /api/users → crea un nuevo usuario
    // @RequestBody deserializa el JSON del cuerpo de la petición a UserDTO
    // @Valid activa las validaciones definidas en UserDTO
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }

    // PUT /api/users/{id} → reemplaza todos los datos de un usuario
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    // DELETE /api/users/{id} → elimina un usuario; responde 204 No Content si fue exitoso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
