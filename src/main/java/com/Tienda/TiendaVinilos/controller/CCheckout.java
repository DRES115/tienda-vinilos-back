package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.model.Pedido;
import com.Tienda.TiendaVinilos.service.CheckoutServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/checkout")
public class CCheckout {

    private final CheckoutServiceImpl checkoutService;

    public CCheckout(CheckoutServiceImpl checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/{clienteId}")
    public ResponseEntity<?> checkout(@PathVariable Long clienteId) {
        try {
            Pedido pedido = checkoutService.checkout(clienteId);
            return ResponseEntity.ok(pedido);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
