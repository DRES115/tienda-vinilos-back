package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;
import com.Tienda.TiendaVinilos.model.DetallePedido;
import com.Tienda.TiendaVinilos.service.DetallePedidoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detalles")
public class CDetallePedido {

    private final DetallePedidoServiceImpl detalleService;

    public CDetallePedido(DetallePedidoServiceImpl detalleService) {
        this.detalleService = detalleService;
    }

    // Crear un detalle de pedido
    @PostMapping("/crear")
    public ResponseEntity<DetallePedidoDTO> crearDetalle(@RequestBody DetallePedidoDTO detalleDTO) {

        if (detalleDTO.getPedidoId() == null || detalleDTO.getViniloId() == null) {
            return ResponseEntity.badRequest().body(null);
        }

        DetallePedido detalle = new DetallePedido();
        detalle.setCantidad(detalleDTO.getCantidad());
        detalle.setSubtotal(detalleDTO.getSubtotal());

        DetallePedidoDTO detalleCreado =
                detalleService.crearDetalle(detalleDTO.getPedidoId(), detalleDTO.getViniloId(), detalle);

        return ResponseEntity.ok(detalleCreado);
    }

    @GetMapping
    public ResponseEntity<List<DetallePedidoDTO>> obtenerTodos() {
        return ResponseEntity.ok(detalleService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePedidoDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(detalleService.obtenerPorId(id));
    }

    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<DetallePedidoDTO>> obtenerPorPedido(@PathVariable Integer pedidoId) {
        return ResponseEntity.ok(detalleService.obtenerPorPedido(pedidoId));
    }

    @GetMapping("/vinilo/{viniloId}")
    public ResponseEntity<List<DetallePedidoDTO>> obtenerPorVinilo(@PathVariable Integer viniloId) {
        return ResponseEntity.ok(detalleService.obtenerPorVinilo(viniloId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetallePedidoDTO> actualizar(
            @PathVariable Integer id,
            @RequestBody DetallePedidoDTO detalleDTO) {

        DetallePedido detalle = new DetallePedido();
        detalle.setCantidad(detalleDTO.getCantidad());
        detalle.setSubtotal(detalleDTO.getSubtotal());

        return ResponseEntity.ok(detalleService.actualizar(id, detalle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        detalleService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
