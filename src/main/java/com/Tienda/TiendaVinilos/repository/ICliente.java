package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICliente extends JpaRepository<Cliente, Long> {

    List<Cliente> findAllByNombre(String nombre);

    Optional<Cliente> findByEmail(String email);

    // ✅ Adaptación SIN romper lógica ni nombres existentes
    default Cliente buscarPorEmail(String email) {
        return findByEmail(email).orElse(null);
    }
}
