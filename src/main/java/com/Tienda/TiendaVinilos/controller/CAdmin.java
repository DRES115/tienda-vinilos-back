package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.service.AdminServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ADMIN/usuarios")
public class CAdmin {

    private final AdminServiceImpl adminService;

    public CAdmin(AdminServiceImpl adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public List<ClienteAdminDTO> listarUsuarios() {
        return adminService.listarClientes();
    }

    @GetMapping("/{id}")
    public ClienteAdminDTO obtenerUsuario(@PathVariable Long id) {
        return adminService.obtenerCliente(id);
    }
}

