package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.Vinilo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IVinilo extends JpaRepository <Vinilo, Integer> {
    List<Vinilo> findAllByTitulo(String titulo);

    @Query("SELECT v FROM Vinilo v WHERE v.genero = :genero")
    List<Vinilo> findByGenero(@Param("genero") String genero);

    List<Vinilo> findByGeneroNombreGenero(String nombreGenero);

}
