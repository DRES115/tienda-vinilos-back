package com.Tienda.TiendaVinilos.mapper;

import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;
import com.Tienda.TiendaVinilos.model.DetallePedido;

public class DetallePedidoMapper {

    public static DetallePedidoDTO toDTO(DetallePedido detalle) {
        if (detalle == null) return null;

        DetallePedidoDTO dto = new DetallePedidoDTO();

        dto.setDetalleId(detalle.getDetalleId());
        dto.setCantidad(detalle.getCantidad());
        dto.setSubtotal(detalle.getSubtotal());

        if (detalle.getVinilo() != null) {
            dto.setViniloId(detalle.getVinilo().getViniloId().intValue());
        }

        if (detalle.getPedido() != null) {
            dto.setPedidoId(detalle.getPedido().getPedidoId().intValue());
        }

        return dto;
    }

    public static DetallePedido toEntity(DetallePedidoDTO dto) {
        if (dto == null) return null;

        DetallePedido detalle = new DetallePedido();

        detalle.setCantidad(dto.getCantidad());
        detalle.setSubtotal(dto.getSubtotal());


        return detalle;
    }
}
