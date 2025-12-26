package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.Artista;
import java.util.List;

public interface ArtistaServiceImpl {

    Artista adicionarArtista(Artista artista);

    List<Artista> consultarArtistas();

    Artista consultarArtistaPorId(Long id);

    List<Artista> buscarPorNombre(String nombre);

    Artista actualizarArtista(Long id, Artista artista);

    void eliminarArtista(Long id);
}
