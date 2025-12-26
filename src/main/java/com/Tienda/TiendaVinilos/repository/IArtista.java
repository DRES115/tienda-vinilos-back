package com.Tienda.TiendaVinilos.repository;


import com.Tienda.TiendaVinilos.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IArtista extends JpaRepository<Artista, Long> {
    List<Artista> findAllByNombreArtista(String nombreArtista);
}