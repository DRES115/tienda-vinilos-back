package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;
import com.Tienda.TiendaVinilos.model.DetallePedido;

import java.util.List;

public interface DetallePedidoServiceImpl {

    DetallePedidoDTO convertirADTO(DetallePedido detalle);

    void eliminar(Integer id);

    List<DetallePedidoDTO> obtenerTodos();

    DetallePedidoDTO obtenerPorId(Integer id);

    List<DetallePedidoDTO> obtenerPorPedido(Integer pedidoId);

    List<DetallePedidoDTO> obtenerPorVinilo(Integer viniloId);

    DetallePedidoDTO agregarVinilo(Integer pedidoId, Integer viniloId);

    DetallePedidoDTO crearDetalle(Integer pedidoId, Integer viniloId, DetallePedido detalle);

    DetallePedidoDTO actualizar(Integer id, DetallePedido nuevoDetalle);
}
