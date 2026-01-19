package com.Tienda.TiendaVinilos.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "CLIENTE")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLIENTE_ID")
    private Long clienteId;

    @Column(name = "NOMBRE", nullable = false, length = 50)
    private String nombre;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 120)
    private String email;

    @Column(name = "TELEFONO", length = 20)
    private String telefono;

    @Column(name = "DIRECCION", length = 200)
    private String direccion;

    @Column(name = "STATUS")
    private String status = "ACTIVO";

    @JsonIgnore
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Pedido> pedidos = new ArrayList<>();

    @Column(name = "ROLE", nullable = false, length = 20)
    private String role = "CLIENTE";

    @Column(name = "PASSWORD", nullable = false, length = 100)
    private String password;

    // 🔹 Constantes para roles
    public static final String ROLE_CLIENTE = "CLIENTE";
    public static final String ROLE_ADMIN = "ADMIN";

    public Cliente() {}

    // Constructor simplificado sin "apellido"
    public Cliente(String nombre, String email, String telefono, String direccion, String password) {
        validarCampos(nombre, email, telefono, direccion);
        this.nombre = nombre.trim();
        this.email = email.trim();
        this.telefono = telefono != null ? telefono.trim() : null;
        this.direccion = direccion != null ? direccion.trim() : null;
        this.password = password; // se hasheará en el service
    }

    private void validarCampos(String nombre, String email, String telefono, String direccion) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacío");
        if (nombre.length() > 50) throw new IllegalArgumentException("El nombre no debe superar 50 caracteres");

        if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException("El email no puede estar vacío");
        if (email.length() > 120) throw new IllegalArgumentException("El email no debe superar 120 caracteres");
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("Debe ser un correo válido");

        if (telefono != null && telefono.length() > 20) throw new IllegalArgumentException("El teléfono no debe superar 20 caracteres");
        if (direccion != null && direccion.length() > 200) throw new IllegalArgumentException("La dirección no debe superar 200 caracteres");
    }

    // 🔹 Getters y setters
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public List<Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
