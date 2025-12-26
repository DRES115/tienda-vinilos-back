package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.MetodoPago;

import java.util.List;

public interface MetodoPagoServiceImpl {

    MetodoPago adicionarMetodoPago(MetodoPago metodoPago);

    List<MetodoPago> consultarMetodosPago();

    MetodoPago consultarMetodoPagoPorId(Long id);

    MetodoPago actualizarMetodoPago(Long id, MetodoPago metodoPago);

    void eliminarMetodoPago(Long id);
}
