package com.Tienda.TiendaVinilos.service;

import com.Tienda.TiendaVinilos.model.Vinilo;
import java.util.List;

public interface ViniloServiceImpl {

    Vinilo adicionarVinilo(Vinilo vinilo);

    List<Vinilo> consultarVinilos();

    Vinilo consultarViniloPorId(Integer id) throws Exception;

    Vinilo actualizarVinilo(Integer id, Vinilo vinilo) throws Exception;

    void eliminarVinilo(Integer id) throws Exception;
}
