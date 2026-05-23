package com.example.orderservice.dto;

// Representa la respuesta que devuelve user-service cuando se consulta un usuario.
// Debe tener los mismos campos que el JSON que retorna user-service en GET /api/users/{id}.
// Jackson deserializa automáticamente el JSON a este objeto.
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;

    public UserResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
