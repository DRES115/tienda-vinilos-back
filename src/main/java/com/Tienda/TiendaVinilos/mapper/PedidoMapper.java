package com.Tienda.TiendaVinilos.mapper;

import com.Tienda.TiendaVinilos.model.Pedido;
import com.Tienda.TiendaVinilos.dto.PedidoDTO;
import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;

import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public static PedidoDTO toDTO(Pedido pedido) {
        if (pedido == null) return null;

        PedidoDTO dto = new PedidoDTO();

        dto.setPedidoId(pedido.getPedidoId());
        dto.setClienteId(
                pedido.getCliente() != null ? pedido.getCliente().getClienteId() : null
        );
        dto.setFecha(pedido.getFechaPedido());
        dto.setTotal(pedido.getTotal());

        List<DetallePedidoDTO> detalles = pedido.getDetalles() == null
                ? List.of()
                : pedido.getDetalles().stream()
                .map(DetallePedidoMapper::toDTO)
                .collect(Collectors.toList());

        dto.setDetalles(detalles);

        return dto;
    }
}

