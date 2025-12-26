package com.Tienda.TiendaVinilos.dto;

import java.math.BigDecimal;
public class DetallePedidoDTO {

    private Long detalleId;
    private Integer cantidad;
    private BigDecimal subtotal;
    private Integer pedidoId;  // Agregar el campo pedidoId
    private Integer viniloId;  // Agregar el campo viniloId

    // Getters and setters
    public Long getDetalleId() { return detalleId; }
    public void setDetalleId(Long detalleId) { this.detalleId = detalleId; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public Integer getPedidoId() { return pedidoId; }
    public void setPedidoId(Integer pedidoId) { this.pedidoId = pedidoId; }

    public Integer getViniloId() { return viniloId; }
    public void setViniloId(Integer viniloId) { this.viniloId = viniloId; }
}
