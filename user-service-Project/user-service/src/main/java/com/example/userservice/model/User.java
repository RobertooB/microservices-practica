package com.example.userservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Entidad JPA que representa la tabla "users" en la base de datos.
// Spring Data JPA se encarga de crear la tabla automáticamente al iniciar.
@Entity
@Table(name = "users")
public class User {

    // ID autogenerado por la base de datos (autoincremental)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @NotBlank valida que el campo no esté vacío al recibir una petición
    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    // @Email valida que el formato del correo sea válido
    // @Column(unique = true) impide emails duplicados en la base de datos
    @Email(message = "El email debe ser válido")
    @NotBlank(message = "El email es obligatorio")
    @Column(unique = true)
    private String email;

    private String phone;

    // Constructor vacío requerido por JPA
    public User() {}

    // Constructor de conveniencia para crear usuarios fácilmente
    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters y setters — JPA y Jackson los usan para leer/escribir los campos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
