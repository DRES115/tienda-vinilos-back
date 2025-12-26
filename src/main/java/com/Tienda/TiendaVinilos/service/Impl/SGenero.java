package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.Genero;
import com.Tienda.TiendaVinilos.repository.IGenero;
import com.Tienda.TiendaVinilos.service.GeneroServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SGenero implements GeneroServiceImpl {

    private final IGenero generoRepository;

    public SGenero(IGenero generoRepository) {
        this.generoRepository = generoRepository;
    }

    @Override
    public Genero adicionarGenero(Genero genero) throws Exception {
        if (genero == null) {
            throw new Exception("El género no puede ser nulo");
        }

        if (genero.getGeneroId() != null) {
            throw new Exception("El generoId no debe ser proporcionado al crear un nuevo género");
        }

        return generoRepository.save(genero);
    }

    @Override
    public List<Genero> consultarGeneros() throws Exception {
        return generoRepository.findAll();
    }

    @Override
    public List<Genero> consultarGenerosPorNombre(String nombreGenero) throws Exception {
        if (nombreGenero == null || nombreGenero.trim().isEmpty()) {
            throw new Exception("Debe ingresar un nombre válido");
        }
        return generoRepository.findAllByNombreGenero(nombreGenero);
    }

    @Override
    public Optional<Genero> consultarGeneroPorId(Long generoId) throws Exception {
        return generoRepository.findById(generoId);
    }

    @Override
    public List<Genero> consultarGenerosPorAtributos(String nombreGenero, Long generoId) throws Exception {
        if ((nombreGenero == null || nombreGenero.trim().isEmpty()) && generoId == null) {
            throw new Exception("Debe ingresar al menos un parámetro válido");
        }
        return generoRepository.findByNombreGeneroContainingOrGeneroId(nombreGenero, generoId);
    }

    @Override
    public Genero actualizarGenero(Long id, Genero genero) throws Exception {
        generoRepository.findById(id)
                .orElseThrow(() -> new Exception("Género no encontrado"));

        genero.setGeneroId(id);
        return generoRepository.save(genero);
    }

    @Override
    public void eliminarGenero(Long id) throws Exception {
        Genero generoExistente = generoRepository.findById(id)
                .orElseThrow(() -> new Exception("Género no encontrado"));
        generoRepository.delete(generoExistente);
    }
}

