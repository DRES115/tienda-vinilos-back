package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import com.Tienda.TiendaVinilos.model.Cliente;

import java.util.List;

public interface ClienteServiceImpl {

    Cliente autenticarCliente(String email, String password);

    Cliente adicionarCliente(Cliente cliente);

    List<Cliente> consultarClientes();

    Cliente consultarClientePorId(Long id);

    Cliente actualizarCliente(Long id, Cliente cliente);

    Cliente actualizarRole(Long id, String nuevoRole);

    ClienteAdminDTO consultarClienteAdmin(Long id);

    // 🔐 CLIENTE - ver su propio perfil
    Cliente consultarClientePorEmail(String email);

    // 🔐 CLIENTE - actualizar su propio perfil
    Cliente actualizarClientePorEmail(String email, Cliente cliente);

    List<ClienteAdminDTO> listarClientesAdmin();

    Cliente actualizarStatus(Long id, String status);

    Cliente buscarPorEmail(String email);

    void eliminarCliente(Long id);


}
