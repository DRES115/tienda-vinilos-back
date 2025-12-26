package com.Tienda.TiendaVinilos.repository;

import com.Tienda.TiendaVinilos.model.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMetodoPago extends JpaRepository<MetodoPago, Long> {

}
