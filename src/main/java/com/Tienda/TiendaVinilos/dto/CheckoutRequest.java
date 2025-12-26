package com.Tienda.TiendaVinilos.dto;

import java.util.List;

public class CheckoutRequest {

    private Long clienteId;
    private List<CheckoutItem> items;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public List<CheckoutItem> getItems() {
        return items;
    }

    public void setItems(List<CheckoutItem> items) {
        this.items = items;
    }
}


