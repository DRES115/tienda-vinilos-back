package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDetallePedido extends JpaRepository<DetallePedido, Integer> {

    List<DetallePedido> findByPedido_PedidoId(Integer pedidoId);

    List<DetallePedido> findByVinilo_ViniloId(Integer viniloId);

    DetallePedido findByPedido_PedidoIdAndVinilo_ViniloId(Integer pedidoId, Integer viniloId);
}
