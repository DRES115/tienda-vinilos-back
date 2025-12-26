package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.Vinilo;
import com.Tienda.TiendaVinilos.repository.IVinilo;
import com.Tienda.TiendaVinilos.service.ViniloServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
