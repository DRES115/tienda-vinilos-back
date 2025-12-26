package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.Genero;

import java.util.List;
import java.util.Optional;

public interface GeneroServiceImpl {

    Genero adicionarGenero(Genero genero) throws Exception;

    List<Genero> consultarGeneros() throws Exception;

    Optional<Genero> consultarGeneroPorId(Long id) throws Exception;

    List<Genero> consultarGenerosPorNombre(String nombreGenero) throws Exception;

    List<Genero> consultarGenerosPorAtributos(String nombreGenero, Long generoId) throws Exception;

    Genero actualizarGenero(Long id, Genero genero) throws Exception;

    void eliminarGenero(Long id) throws Exception;
}
