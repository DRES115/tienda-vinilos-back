package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.Artista;
import com.Tienda.TiendaVinilos.repository.IArtista;
import com.Tienda.TiendaVinilos.service.ArtistaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SArtista implements ArtistaServiceImpl {

    @Autowired
    private IArtista artistaRepository;

    @Override
    public Artista adicionarArtista(Artista artista) {
        return artistaRepository.save(artista);
    }

    @Override
    public List<Artista> consultarArtistas() {
        return artistaRepository.findAll();
    }

    @Override
    public Artista consultarArtistaPorId(Long id) {
        return artistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artista no encontrado con ID: " + id));
    }

    @Override
    public List<Artista> buscarPorNombre(String nombre) {
        return artistaRepository.findAllByNombreArtista(nombre);
    }

    @Override
    public Artista actualizarArtista(Long id, Artista artista) {
        Artista existente = consultarArtistaPorId(id);
        existente.setNombreArtista(artista.getNombreArtista());
        return artistaRepository.save(existente);
    }

    @Override
    public void eliminarArtista(Long id) {
        artistaRepository.deleteById(id);
    }
}
