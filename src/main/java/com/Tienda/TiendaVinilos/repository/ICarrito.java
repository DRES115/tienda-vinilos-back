package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICarrito extends JpaRepository<Carrito, Long> {

    Optional<Carrito> findByCliente_ClienteId(Long clienteId);
}