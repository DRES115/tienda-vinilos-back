package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.dto.CheckoutRequest;
import com.Tienda.TiendaVinilos.model.EstadoPedido;
import com.Tienda.TiendaVinilos.model.Pedido;
import java.util.List;

public interface PedidoServiceImpl {

    Pedido adicionarPedido(Pedido pedido);

    List<Pedido> consultarPedidos();

    Pedido consultarPedidoPorId(Long id);

    Pedido actualizarPedido(Long id, Pedido pedido);

    void eliminarPedido(Long id);

    Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado);

    Pedido checkout(CheckoutRequest request);

}
