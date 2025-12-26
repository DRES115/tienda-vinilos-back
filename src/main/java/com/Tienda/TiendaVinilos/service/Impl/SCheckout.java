package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.*;
import com.Tienda.TiendaVinilos.repository.*;
import com.Tienda.TiendaVinilos.service.CheckoutServiceImpl;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SCheckout implements CheckoutServiceImpl {

    private final ICarrito carritoRepository;
    private final ICarritoItem carritoItemRepository;
    private final IPedido pedidoRepository;
    private final IDetallePedido detallePedidoRepository;
    private final IVinilo viniloRepository;

    public SCheckout(ICarrito carritoRepository,
                     ICarritoItem carritoItemRepository,
                     IPedido pedidoRepository,
                     IDetallePedido detallePedidoRepository,
                     IVinilo viniloRepository) {

        this.carritoRepository = carritoRepository;
        this.carritoItemRepository = carritoItemRepository;
        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.viniloRepository = viniloRepository;
    }

    @Override
    @Transactional
    public Pedido checkout(Long clienteId) throws Exception {

        Carrito carrito = carritoRepository.findByCliente_ClienteId(clienteId)
                .orElseThrow(() -> new Exception("El cliente no tiene un carrito creado"));

        List<CarritoItem> items = carritoItemRepository.findByCarrito_CarritoId(carrito.getCarritoId());
        if (items.isEmpty()) {
            throw new Exception("El carrito está vacío");
        }

        // Validar stock disponible
        for (CarritoItem item : items) {

            Vinilo vinilo = viniloRepository.findById(item.getVinilo().getViniloId())
                    .orElseThrow(() -> new Exception("Vinilo no encontrado"));

            if (vinilo.getStock() < item.getCantidad()) {
                throw new Exception("No hay stock suficiente para: " + vinilo.getTitulo());
            }
        }

        // Crear el pedido
        Pedido pedido = new Pedido();
        pedido.setCliente(carrito.getCliente());
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setTotal(BigDecimal.ZERO); // Inicial

        pedido = pedidoRepository.save(pedido);

        BigDecimal total = BigDecimal.ZERO;

        // Crear detalles de pedido + actualizar stock
        for (CarritoItem item : items) {

            Vinilo vinilo = viniloRepository.findById(item.getVinilo().getViniloId())
                    .orElseThrow(() -> new Exception("Vinilo no encontrado"));

            BigDecimal subtotal = vinilo.getPrecio()
                    .multiply(BigDecimal.valueOf(item.getCantidad()));

            total = total.add(subtotal);

            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setVinilo(vinilo);
            detalle.setCantidad(item.getCantidad());
            detalle.setSubtotal(subtotal);

            detallePedidoRepository.save(detalle);

            // actualizar stock
            vinilo.setStock(vinilo.getStock() - item.getCantidad());
            viniloRepository.save(vinilo);
        }

        pedido.setTotal(total);
        pedidoRepository.save(pedido);

        // Vaciar carrito
        carritoItemRepository.deleteAll(items);

        return pedido;
    }
}



