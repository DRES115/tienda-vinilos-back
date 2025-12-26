package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPedido extends JpaRepository<Pedido, Long> {

    List<Pedido> findByPedidoId(Long pedidoId);}
