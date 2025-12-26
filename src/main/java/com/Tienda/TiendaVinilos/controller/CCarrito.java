package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.service.CarritoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carrito")
public class CCarrito {

    private final CarritoServiceImpl carritoService;

    public CCarrito(CarritoServiceImpl carritoService) {
        this.carritoService = carritoService;
    }

    @PostMapping("/crear/{clienteId}")
    public ResponseEntity<?> crearCarrito(@PathVariable Long clienteId) {
        try {
            return ResponseEntity.ok(carritoService.crearCarrito(clienteId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{clienteId}/items")
    public ResponseEntity<?> listarItems(@PathVariable Long clienteId) {
        try {
            return ResponseEntity.ok(carritoService.listarItems(clienteId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{clienteId}/agregar/{viniloId}")
    public ResponseEntity<?> agregarItem(
            @PathVariable Long clienteId,
            @PathVariable Long viniloId,
            @RequestParam int cantidad) {

        try {
            return ResponseEntity.ok(carritoService.agregarItem(clienteId, viniloId, cantidad));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{clienteId}/eliminar/{viniloId}")
    public ResponseEntity<?> eliminarItem(
            @PathVariable Long clienteId,
            @PathVariable Long viniloId) {

        try {
            carritoService.eliminarItem(clienteId, viniloId);
            return ResponseEntity.ok("Item eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/vaciar/{clienteId}")
    public ResponseEntity<?> vaciarCarrito(@PathVariable Long clienteId) {
        try {
            carritoService.vaciarCarrito(clienteId);
            return ResponseEntity.ok("Carrito vaciado correctamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}


