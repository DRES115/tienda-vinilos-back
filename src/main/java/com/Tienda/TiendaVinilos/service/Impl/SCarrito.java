package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.*;
import com.Tienda.TiendaVinilos.repository.*;
import com.Tienda.TiendaVinilos.service.CarritoServiceImpl;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Transactional
@Service
public class SCarrito implements CarritoServiceImpl {

    @Autowired
    private ICarrito carritoRepository;

    @Autowired
    private ICarritoItem carritoItemRepository;

    @Autowired
    private ICliente clienteRepository;

    @Autowired
    private IVinilo viniloRepository;

    @Override
    public Carrito crearCarrito(Long clienteId) throws Exception {

        return carritoRepository.findByCliente_ClienteId(clienteId)
                .orElseGet(() -> {
                    try {
                        Cliente cliente = clienteRepository.findById(clienteId)
                                .orElseThrow(() -> new Exception("Cliente no encontrado"));

                        Carrito nuevo = new Carrito();
                        nuevo.setCliente(cliente);

                        Date fecha = Date.from(LocalDateTime.now()
                                .atZone(ZoneId.systemDefault()).toInstant());

                        nuevo.setFechaCreacion(fecha);
                        nuevo.setFechaActualizacion(fecha);

                        return carritoRepository.save(nuevo);

                    } catch (Exception e) {
                        throw new RuntimeException(e.getMessage());
                    }
                });
    }

    @Override
    public Carrito obtenerCarrito(Long clienteId) throws Exception {
        return carritoRepository.findByCliente_ClienteId(clienteId)
                .orElseThrow(() -> new Exception("El cliente no tiene carrito"));
    }

    @Override
    public List<CarritoItem> listarItems(Long clienteId) throws Exception {
        Carrito carrito = obtenerCarrito(clienteId);
        return carritoItemRepository.findByCarrito_CarritoId(carrito.getCarritoId());
    }

    @Override
    public CarritoItem agregarItem(Long clienteId, Long viniloId, int cantidad) throws Exception {

        if (cantidad <= 0)
            throw new Exception("La cantidad debe ser mayor a 0");

        Carrito carrito = crearCarrito(clienteId);

        Vinilo vinilo = viniloRepository.findById(viniloId.intValue())
                .orElseThrow(() -> new Exception("Vinilo no encontrado"));

        if (vinilo.getStock() < cantidad)
            throw new Exception("Stock insuficiente");

        CarritoItem item = carritoItemRepository.findByCarritoAndVinilo(carrito, vinilo);

        if (item != null) {
            int nuevaCantidad = item.getCantidad() + cantidad;

            if (nuevaCantidad > vinilo.getStock())
                throw new Exception("La cantidad excede el stock disponible");

            item.setCantidad(nuevaCantidad);
            item.setSubtotal(
                    vinilo.getPrecio().multiply(BigDecimal.valueOf(nuevaCantidad))
            );

        } else {
            item = new CarritoItem();
            item.setCarrito(carrito);
            item.setVinilo(vinilo);
            item.setCantidad(cantidad);
            item.setPrecioUnitario(vinilo.getPrecio());
            item.setSubtotal(
                    vinilo.getPrecio().multiply(BigDecimal.valueOf(cantidad))
            );
        }

        actualizarFecha(carrito);
        carritoRepository.save(carrito);

        return carritoItemRepository.save(item);
    }

    @Override
    public void eliminarItem(Long clienteId, Long viniloId) throws Exception {

        Carrito carrito = obtenerCarrito(clienteId);

        Vinilo vinilo = viniloRepository.findById(viniloId.intValue())
                .orElseThrow(() -> new Exception("Vinilo no encontrado"));

        CarritoItem item = carritoItemRepository.findByCarritoAndVinilo(carrito, vinilo);

        if (item == null)
            throw new Exception("El item no está en el carrito");

        carritoItemRepository.delete(item);

        actualizarFecha(carrito);
        carritoRepository.save(carrito);
    }

    @Override
    public void vaciarCarrito(Long clienteId) throws Exception {

        Carrito carrito = obtenerCarrito(clienteId);

        List<CarritoItem> items = carritoItemRepository.findByCarrito_CarritoId(carrito.getCarritoId());

        carritoItemRepository.deleteAll(items);

        actualizarFecha(carrito);
        carritoRepository.save(carrito);
    }

    private void actualizarFecha(Carrito carrito) {
        Date fecha = Date.from(LocalDateTime.now()
                .atZone(ZoneId.systemDefault()).toInstant());
        carrito.setFechaActualizacion(fecha);
    }
}

