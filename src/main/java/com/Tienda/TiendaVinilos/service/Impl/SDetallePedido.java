package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;
import com.Tienda.TiendaVinilos.model.DetallePedido;
import com.Tienda.TiendaVinilos.model.EstadoPedido;
import com.Tienda.TiendaVinilos.model.Pedido;
import com.Tienda.TiendaVinilos.model.Vinilo;
import com.Tienda.TiendaVinilos.repository.IDetallePedido;
import com.Tienda.TiendaVinilos.repository.IPedido;
import com.Tienda.TiendaVinilos.repository.IVinilo;
import com.Tienda.TiendaVinilos.service.DetallePedidoServiceImpl;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.Tienda.TiendaVinilos.service.PedidoServiceImpl;



import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SDetallePedido implements DetallePedidoServiceImpl {

    private final IDetallePedido detallePedidoRepository;
    private final IPedido pedidoRepository;
    private final IVinilo viniloRepository;
    private final PedidoServiceImpl pedidoService;

    public SDetallePedido(IDetallePedido detallePedidoRepository,
                          IPedido pedidoRepository,
                          IVinilo viniloRepository,
                          PedidoServiceImpl pedidoService) {

        this.detallePedidoRepository = detallePedidoRepository;
        this.pedidoRepository = pedidoRepository;
        this.viniloRepository = viniloRepository;
        this.pedidoService = pedidoService;

    }

    @Override
    public DetallePedidoDTO convertirADTO(DetallePedido detalle) {

        DetallePedidoDTO dto = new DetallePedidoDTO();
        dto.setDetalleId(detalle.getDetalleId());
        dto.setCantidad(detalle.getCantidad());
        dto.setSubtotal(detalle.getSubtotal());

        Integer pedidoId = (detalle.getPedido() != null)
                ? Math.toIntExact(detalle.getPedido().getPedidoId()) : null;

        Integer viniloId = (detalle.getVinilo() != null)
                ? detalle.getVinilo().getViniloId() : null;

        dto.setPedidoId(pedidoId);
        dto.setViniloId(viniloId);

        return dto;
    }

    @Override
    public void eliminar(Integer id) {
        detallePedidoRepository.deleteById(id);
    }

    @Override
    public List<DetallePedidoDTO> obtenerTodos() {
        return detallePedidoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }


    @Override
    public DetallePedidoDTO obtenerPorId(Integer id) {
        DetallePedido detalle = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DetallePedido no encontrado con ID " + id));

        return convertirADTO(detalle);
    }

    @Override
    public List<DetallePedidoDTO> obtenerPorPedido(Integer pedidoId) {
        return detallePedidoRepository.findByPedido_PedidoId(pedidoId)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<DetallePedidoDTO> obtenerPorVinilo(Integer viniloId) {
        return detallePedidoRepository.findByVinilo_ViniloId(viniloId)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    public DetallePedidoDTO agregarVinilo(Integer pedidoId, Integer viniloId) {

        Pedido pedido = pedidoRepository.findById(Long.valueOf(pedidoId))
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID " + pedidoId));

        Vinilo vinilo = viniloRepository.findById(viniloId)
                .orElseThrow(() -> new RuntimeException("Vinilo no encontrado con ID " + viniloId));

        DetallePedido existente =
                detallePedidoRepository.findByPedido_PedidoIdAndVinilo_ViniloId(pedidoId, viniloId);

        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + 1);

            BigDecimal subtotal = vinilo.getPrecio()
                    .multiply(BigDecimal.valueOf(existente.getCantidad()));

            existente.setSubtotal(subtotal);

            return convertirADTO(detallePedidoRepository.save(existente));
        }

        DetallePedido nuevo = new DetallePedido();
        nuevo.setPedido(pedido);
        nuevo.setVinilo(vinilo);
        nuevo.setCantidad(1);
        nuevo.setSubtotal(vinilo.getPrecio());

        return convertirADTO(detallePedidoRepository.save(nuevo));
    }

    @Override
    public DetallePedidoDTO crearDetalle(Integer pedidoId, Integer viniloId, DetallePedido detalle) {

        Pedido pedido = pedidoRepository.findById(Long.valueOf(pedidoId))
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID " + pedidoId));

        Vinilo vinilo = viniloRepository.findById(viniloId)
                .orElseThrow(() -> new RuntimeException("Vinilo no encontrado con ID " + viniloId));

        detalle.setPedido(pedido);
        detalle.setVinilo(vinilo);

        return convertirADTO(detallePedidoRepository.save(detalle));
    }

    @Override
    public DetallePedidoDTO actualizar(Integer id, DetallePedido nuevoDetalle) {

        DetallePedido existente = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DetallePedido no encontrado con ID " + id));

        existente.setCantidad(nuevoDetalle.getCantidad());
        existente.setSubtotal(nuevoDetalle.getSubtotal());

        return convertirADTO(detallePedidoRepository.save(existente));
    }

    @Transactional
    public DetallePedido agregarProducto(Long pedidoId, Vinilo vinilo, int cantidad) {

        Pedido pedido = pedidoService.consultarPedidoPorId(pedidoId);

        if (pedido.getEstado() != EstadoPedido.PENDIENTE) {
            throw new RuntimeException("No se pueden agregar productos a este pedido");
        }

        DetallePedido detalle = new DetallePedido();
        detalle.setPedido(pedido);
        detalle.setVinilo(vinilo);
        detalle.setCantidad(cantidad);

        BigDecimal subtotal = vinilo.getPrecio()
                .multiply(BigDecimal.valueOf(cantidad));

        detalle.setSubtotal(subtotal);

        detallePedidoRepository.save(detalle);

        // actualizar total pedido
        pedido.setTotal(pedido.getTotal().add(subtotal));

        return detalle;
    }

}
