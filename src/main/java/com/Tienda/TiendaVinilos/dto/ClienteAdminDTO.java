package com.Tienda.TiendaVinilos.dto;

public class ClienteAdminDTO {

    private Long id;
    private String email;
    private String role;
    private String status;
    private String password;

    public ClienteAdminDTO(Long id, String email, String role, String status) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.status = status;
        this.password = null;
    }

    public ClienteAdminDTO(Long id, String email, String role, String status, String password) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.status = status;
        this.password = password;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public String getPassword() { return password; }
}

