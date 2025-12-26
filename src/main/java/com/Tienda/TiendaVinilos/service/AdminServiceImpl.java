package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.dto.ClienteAdminDTO;
import java.util.List;

public interface AdminServiceImpl {

    List<ClienteAdminDTO> listarClientes();
    ClienteAdminDTO obtenerCliente(Long id);
}
