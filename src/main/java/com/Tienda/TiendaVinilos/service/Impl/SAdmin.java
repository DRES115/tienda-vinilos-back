package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.model.Cliente;
import com.Tienda.TiendaVinilos.repository.ICliente;
import com.Tienda.TiendaVinilos.service.AdminServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SAdmin implements AdminServiceImpl {

    private final ICliente clienteRepository;

    public SAdmin(ICliente clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<ClienteAdminDTO> listarClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(c -> new ClienteAdminDTO(
                        c.getClienteId(),
                        c.getEmail(),
                        c.getRole(),
                        c.getStatus()
                ))
                .toList();
    }

    @Override
    public ClienteAdminDTO obtenerCliente(Long id) {
        Cliente c = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return new ClienteAdminDTO(
                c.getClienteId(),
                c.getEmail(),
                c.getRole(),
                c.getStatus()
        );
    }
}
