package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IGenero extends JpaRepository<Genero, Long> {

    List<Genero> findAllByNombreGenero(String nombreGenero);

    Optional<Genero> findById(Long generoId); // Método estándar de JpaRepository para buscar por ID

    List<Genero> findByNombreGeneroContainingOrGeneroId(String nombreGenero, Long generoId);
}
