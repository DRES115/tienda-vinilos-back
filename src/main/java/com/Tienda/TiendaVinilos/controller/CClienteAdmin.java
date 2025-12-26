package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.service.ClienteServiceImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/clientes")
public class CClienteAdmin {

    private final ClienteServiceImpl clienteService;

    public CClienteAdmin(ClienteServiceImpl clienteService) {
        this.clienteService = clienteService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ClienteAdminDTO consultarClienteAdmin(@PathVariable Long id) {
        return clienteService.consultarClienteAdmin(id);
    }
}
