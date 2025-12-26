package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.dto.CheckoutItem;
import com.Tienda.TiendaVinilos.dto.CheckoutRequest;
import com.Tienda.TiendaVinilos.dto.ClienteResponseDTO;
import com.Tienda.TiendaVinilos.dto.PedidoResponseDTO;
import com.Tienda.TiendaVinilos.model.*;
import com.Tienda.TiendaVinilos.repository.IDetallePedido;
import com.Tienda.TiendaVinilos.repository.IPedido;
import com.Tienda.TiendaVinilos.repository.IVinilo;
import com.Tienda.TiendaVinilos.service.ClienteServiceImpl;
import com.Tienda.TiendaVinilos.service.PedidoServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SPedido implements PedidoServiceImpl {

    private final IPedido pedidoRepository;
    private final IVinilo viniloRepository;
    private final IDetallePedido detallePedidoRepository;
    private final ClienteServiceImpl clienteService;

    public SPedido(
            IPedido pedidoRepository,
            IVinilo viniloRepository,
            IDetallePedido detallePedidoRepository,
            ClienteServiceImpl clienteService
    ) {
        this.pedidoRepository = pedidoRepository;
        this.viniloRepository = viniloRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.clienteService = clienteService;
    }

    public Pedido crearPedido(Cliente cliente) {
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setTotal(BigDecimal.ZERO);
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido adicionarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public List<Pedido> consultarPedidos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido consultarPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new org.springframework.web.server.ResponseStatusException(
                                org.springframework.http.HttpStatus.NOT_FOUND,
                                "Pedido no encontrado"
                        )
                );
    }


    @Override
    public Pedido actualizarPedido(Long id, Pedido pedidoActualizado) {

        Pedido pedidoExistente = consultarPedidoPorId(id);

        pedidoExistente.setEstado(pedidoActualizado.getEstado());
        pedidoExistente.setMetodoPago(pedidoActualizado.getMetodoPago());
        pedidoExistente.setTotal(pedidoActualizado.getTotal());

        return pedidoRepository.save(pedidoExistente);
    }

    @Override
    public void eliminarPedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido no encontrado");
        }
        pedidoRepository.deleteById(id);
    }

    @Transactional
    public Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado) {

        Pedido pedido = consultarPedidoPorId(pedidoId);

        if (!esTransicionValida(pedido.getEstado(), nuevoEstado)) {
            throw new RuntimeException(
                    "No se puede cambiar el estado de " +
                            pedido.getEstado() + " a " + nuevoEstado
            );
        }

        pedido.setEstado(nuevoEstado);
        return pedido;
    }

    private boolean esTransicionValida(EstadoPedido actual, EstadoPedido nuevo) {
        return switch (actual) {
            case PENDIENTE -> nuevo == EstadoPedido.PAGADO
                    || nuevo == EstadoPedido.CANCELADO;
            case PAGADO -> nuevo == EstadoPedido.ENVIADO;
            case ENVIADO -> nuevo == EstadoPedido.ENTREGADO;
            default -> false;
        };
    }

    @Override
    @Transactional
    public Pedido checkout(CheckoutRequest request) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        Cliente cliente =
                clienteService.consultarClientePorId(request.getClienteId());

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setTotal(BigDecimal.ZERO);

        BigDecimal total = BigDecimal.ZERO;

        for (CheckoutItem item : request.getItems()) {

            Vinilo vinilo = viniloRepository.findById(item.getViniloId())
                    .orElseThrow(() -> new RuntimeException("Vinilo no encontrado"));

            if (vinilo.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + vinilo.getTitulo());
            }

            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setVinilo(vinilo);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(vinilo.getPrecio());

            BigDecimal subtotal = vinilo.getPrecio()
                    .multiply(BigDecimal.valueOf(item.getCantidad()));

            detalle.setSubtotal(subtotal);
            pedido.addDetalle(detalle);

            vinilo.setStock(vinilo.getStock() - item.getCantidad());
            total = total.add(subtotal);
        }

        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }


    private PedidoResponseDTO mapToResponse(Pedido pedido) {

        Cliente cliente = pedido.getCliente();

        ClienteResponseDTO clienteDTO = new ClienteResponseDTO();
        clienteDTO.setClienteId(cliente.getClienteId());
        clienteDTO.setNombre(cliente.getNombre());
        clienteDTO.setEmail(cliente.getEmail());
        clienteDTO.setTelefono(cliente.getTelefono());
        clienteDTO.setDireccion(cliente.getDireccion());
        clienteDTO.setStatus(cliente.getStatus());
        clienteDTO.setRole(cliente.getRole());

        PedidoResponseDTO response = new PedidoResponseDTO();
        response.setPedidoId(pedido.getPedidoId());
        response.setCliente(clienteDTO);
        response.setFechaPedido(pedido.getFechaPedido());
        response.setTotal(pedido.getTotal());

        return response;
    }
}
