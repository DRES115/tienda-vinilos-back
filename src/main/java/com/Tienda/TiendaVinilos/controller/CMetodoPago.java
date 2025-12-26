package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.model.MetodoPago;
import com.Tienda.TiendaVinilos.service.MetodoPagoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metodo-pago")
public class CMetodoPago {

    private final MetodoPagoServiceImpl metodoPagoService;

    public CMetodoPago(MetodoPagoServiceImpl metodoPagoService) {
        this.metodoPagoService = metodoPagoService;
    }

    @PostMapping
    public ResponseEntity<MetodoPago> adicionarMetodoPago(@RequestBody MetodoPago metodoPago) {
        return ResponseEntity.ok(metodoPagoService.adicionarMetodoPago(metodoPago));
    }

    @GetMapping
    public ResponseEntity<List<MetodoPago>> consultarMetodosPago() {
        return ResponseEntity.ok(metodoPagoService.consultarMetodosPago());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> consultarMetodoPagoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(metodoPagoService.consultarMetodoPagoPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetodoPago> actualizarMetodoPago(
            @PathVariable Long id,
            @RequestBody MetodoPago metodoPago) {

        return ResponseEntity.ok(metodoPagoService.actualizarMetodoPago(id, metodoPago));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarMetodoPago(@PathVariable Long id) {
        metodoPagoService.eliminarMetodoPago(id);
        return ResponseEntity.ok("Método de pago eliminado correctamente");
    }
}
