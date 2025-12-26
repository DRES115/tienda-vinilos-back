package com.Tienda.TiendaVinilos.repository;


import com.Tienda.TiendaVinilos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICliente extends JpaRepository<Cliente, Long> {

    List<Cliente> findAllByNombre(String nombre);

    Cliente findByEmail(String email);
}