package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.dto.ViniloDTO;
import com.Tienda.TiendaVinilos.model.Vinilo;
import com.Tienda.TiendaVinilos.repository.IVinilo;
import com.Tienda.TiendaVinilos.service.ViniloServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SVinilo implements ViniloServiceImpl {

    @Autowired
    private IVinilo viniloRepository;


    @Override
    public Vinilo adicionarVinilo(Vinilo vinilo) {
        return viniloRepository.save(vinilo);
    }

    @Override
    public List<Vinilo> consultarVinilos() {
        return viniloRepository.findAll();
    }

    @Override
    public Vinilo consultarViniloPorId(Integer id) throws Exception {
        return viniloRepository.findById(id)
                .orElseThrow(() -> new Exception("Vinilo no encontrado"));
    }

    @Override
    public Vinilo actualizarVinilo(Integer id, Vinilo vinilo) throws Exception {
        viniloRepository.findById(id)
                .orElseThrow(() -> new Exception("Vinilo no encontrado"));
        vinilo.setViniloId(id);
        return viniloRepository.save(vinilo);
    }

    @Override
    public void eliminarVinilo(Integer id) throws Exception {
        if (!viniloRepository.existsById(id)) {
            throw new Exception("Vinilo no encontrado");
        }
        viniloRepository.deleteById(id);
    }

    // ================= POR GÉNERO (ENTIDAD) =================

    @Override
    public Map<String, List<Vinilo>> obtenerVinilosPorGenero() {
        Map<String, List<Vinilo>> mapa = new HashMap<>();
        mapa.put("ROCK", viniloRepository.findByGeneroNombreGenero("Rock"));
        mapa.put("POP", viniloRepository.findByGeneroNombreGenero("Pop"));
        mapa.put("TRAP", viniloRepository.findByGeneroNombreGenero("Trap"));
        mapa.put("METAL", viniloRepository.findByGeneroNombreGenero("Metal Core"));
        return mapa;
    }

    // ================= POR GÉNERO (DTO) =================
    // 🔥 ESTE ES EL MÉTODO QUE DEBE USAR EL CONTROLLER

    @Override
    public Map<String, List<ViniloDTO>> obtenerVinilosPorGeneroDTO() {

        Map<String, List<Vinilo>> vinilos = obtenerVinilosPorGenero();
        Map<String, List<ViniloDTO>> response = new HashMap<>();

        vinilos.forEach((genero, lista) -> {
            response.put(genero, convertir(lista));
        });

        return response;
    }

    // ================= MAPPER ÚNICO =================

    private List<ViniloDTO> convertir(List<Vinilo> vinilos) {

        return vinilos.stream().map(v -> {

            ViniloDTO dto = new ViniloDTO();

            dto.setViniloId(v.getViniloId());
            dto.setTitulo(v.getTitulo());
            dto.setPrecio(v.getPrecio());
            dto.setStock(v.getStock());

            dto.setImagen(v.getImagen());

            dto.setGenero(v.getGenero().getNombreGenero());

            dto.setArtista(v.getArtista().getNombreArtista());

            return dto;

        }).collect(Collectors.toList());
    }
}
