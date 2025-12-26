package com.Tienda.TiendaVinilos.service.Impl;

import com.Tienda.TiendaVinilos.model.MetodoPago;
import com.Tienda.TiendaVinilos.repository.IMetodoPago;
import com.Tienda.TiendaVinilos.service.MetodoPagoServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SMetodoPago implements MetodoPagoServiceImpl {

    private final IMetodoPago metodoPagoRepository;

    public SMetodoPago(IMetodoPago metodoPagoRepository) {
        this.metodoPagoRepository = metodoPagoRepository;
    }

    @Override
    public MetodoPago adicionarMetodoPago(MetodoPago metodoPago) {
        return metodoPagoRepository.save(metodoPago);
    }

    @Override
    public List<MetodoPago> consultarMetodosPago() {
        return metodoPagoRepository.findAll();
    }

    @Override
    public MetodoPago consultarMetodoPagoPorId(Long id) {
        return metodoPagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Método de pago no encontrado"));
    }

    @Override
    public MetodoPago actualizarMetodoPago(Long id, MetodoPago metodoPago) {
        MetodoPago existente = metodoPagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Método de pago no encontrado"));

        existente.setDescripcion(metodoPago.getDescripcion());
        return metodoPagoRepository.save(existente);
    }

    @Override
    public void eliminarMetodoPago(Long id) {
        if (!metodoPagoRepository.existsById(id)) {
            throw new RuntimeException("Método de pago no encontrado");
        }
        metodoPagoRepository.deleteById(id);
    }
}
