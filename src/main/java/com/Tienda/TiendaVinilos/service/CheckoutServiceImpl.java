package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.Pedido;

public interface CheckoutServiceImpl {

    Pedido checkout(Long clienteId) throws Exception;
}
