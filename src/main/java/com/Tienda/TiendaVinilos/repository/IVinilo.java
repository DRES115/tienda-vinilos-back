package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Vinilo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IVinilo extends JpaRepository <Vinilo, Integer> {
    List<Vinilo> findAllByTitulo(String titulo);
}
