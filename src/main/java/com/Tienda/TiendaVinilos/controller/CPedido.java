package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.CheckoutRequest;
import com.Tienda.TiendaVinilos.dto.ClienteResponseDTO;
import com.Tienda.TiendaVinilos.dto.PedidoResponseDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.model.EstadoPedido;
import com.Tienda.TiendaVinilos.model.Pedido;
import com.Tienda.TiendaVinilos.service.PedidoServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class CPedido {

    private final PedidoServiceImpl pedidoService;

    public CPedido(PedidoServiceImpl pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<Pedido> adicionarPedido(@RequestBody Pedido pedido) {
        return ResponseEntity.ok(
                pedidoService.adicionarPedido(pedido)
        );
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> consultarPedidos() {
        return ResponseEntity.ok(
                pedidoService.consultarPedidos()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> consultarPedidoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(
                pedidoService.consultarPedidoPorId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(
            @PathVariable Long id,
            @RequestBody Pedido pedido
    ) {
        return ResponseEntity.ok(
                pedidoService.actualizarPedido(id, pedido)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.ok("Pedido eliminado correctamente");
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoPedido estado
    ) {
        pedidoService.cambiarEstado(id, estado);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/checkout")
    public ResponseEntity<PedidoResponseDTO> checkout(
            @RequestBody CheckoutRequest request
    ) {
        Pedido pedido = pedidoService.checkout(request);
        return ResponseEntity.ok(toResponse(pedido));
    }

    private PedidoResponseDTO toResponse(Pedido pedido) {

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

        // MetodoPago NO es enum → toString()
        response.setMetodoPago(
                pedido.getMetodoPago() != null
                        ? pedido.getMetodoPago().toString()
                        : null
        );

        response.setEstado(
                pedido.getEstado() != null
                        ? pedido.getEstado().toString()
                        : null
        );

        return response;
    }
}
