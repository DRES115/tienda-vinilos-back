package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.service.ClienteServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cliente")
public class CCliente {

    private final ClienteServiceImpl clienteService;

    public CCliente(ClienteServiceImpl clienteService) {
        this.clienteService = clienteService;
    }



    // 🔐 CLIENTE ve SU propio perfil (por email del JWT)
    @PreAuthorize("hasRole('CLIENTE')")
    @GetMapping("/perfil")
    public Cliente verMiPerfil(Authentication authentication) {
        String email = authentication.getName();
        return clienteService.consultarClientePorEmail(email);
    }

    // 🔐 CLIENTE actualiza SU información
    @PreAuthorize("hasRole('CLIENTE')")
    @PutMapping("/perfil")
    public Cliente actualizarMiPerfil(
            Authentication authentication,
            @RequestBody Cliente cliente
    ) {
        String email = authentication.getName();
        return clienteService.actualizarClientePorEmail(email, cliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/{id}")
    public ClienteAdminDTO consultarClienteAdmin(@PathVariable Long id) {
        return clienteService.consultarClienteAdmin(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/admin/{id}/role")
    public Cliente actualizarRole(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        String nuevoRole = body.get("role");
        return clienteService.actualizarRole(id, nuevoRole);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/admin/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
    }

    @PreAuthorize("hasRole('CLIENTE')")
    @GetMapping("/me")
    public ResponseEntity<Cliente> getClienteAutenticado(Authentication auth) {

        String email = auth.getName();
        Cliente cliente = clienteService.buscarPorEmail(email);

        return ResponseEntity.ok(cliente);
    }

}
