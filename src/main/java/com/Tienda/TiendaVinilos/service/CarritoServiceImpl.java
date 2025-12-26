package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.Carrito;
import com.Tienda.TiendaVinilos.model.CarritoItem;

import java.util.List;

public interface CarritoServiceImpl {

    Carrito crearCarrito(Long clienteId) throws Exception;

    Carrito obtenerCarrito(Long clienteId) throws Exception;

    List<CarritoItem> listarItems(Long clienteId) throws Exception;

    CarritoItem agregarItem(Long clienteId, Long viniloId, int cantidad) throws Exception;

    void eliminarItem(Long clienteId, Long viniloId) throws Exception;

    void vaciarCarrito(Long clienteId) throws Exception;
}
