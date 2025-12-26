package com.Tienda.TiendaVinilos.model;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "METODO_PAGO")
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "METODO_PAGO_ID")
    private Long metodoPagoId;

    @Column(name = "DESCRIPCION", nullable = false, length = 100)
    private String descripcion;

    @JsonIgnore
    @OneToMany(mappedBy = "metodoPago", fetch = FetchType.LAZY)
    private List<Pedido> pedidos = new ArrayList<>();

    public MetodoPago() {}

    public Long getMetodoPagoId() { return metodoPagoId; }
    public void setMetodoPagoId(Long metodoPagoId) { this.metodoPagoId = metodoPagoId; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
}
