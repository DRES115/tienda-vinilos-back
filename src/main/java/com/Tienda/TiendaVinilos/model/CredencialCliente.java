
package com.Tienda.TiendaVinilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CREDENCIAL_CLIENTE", indexes = {
        @Index(name = "ix_cred_cliente_id", columnList = "CLIENTE_ID", unique = true)
})
public class CredencialCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CREDENCIAL_ID")
    private Long credencialId;

    @Column(name = "CLIENTE_ID", nullable = false, unique = true)
    private Long clienteId;

    @Column(name = "PASSWORD_HASH", nullable = false, length = 120)
    private String passwordHash;

    // Getters & Setters
    public Long getCredencialId() { return credencialId; }
    public void setCredencialId(Long credencialId) { this.credencialId = credencialId; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}
