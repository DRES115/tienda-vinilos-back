package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Carrito;
import com.Tienda.TiendaVinilos.model.CarritoItem;
import com.Tienda.TiendaVinilos.model.Vinilo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICarritoItem extends JpaRepository<CarritoItem, Long> {

    List<CarritoItem> findByCarrito_CarritoId(Long carritoId);

    CarritoItem findByCarritoAndVinilo(Carrito carrito, Vinilo vinilo);}
