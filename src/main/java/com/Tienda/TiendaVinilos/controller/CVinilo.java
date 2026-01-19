package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.dto.DetallePedidoDTO;
import com.Tienda.TiendaVinilos.dto.ViniloDTO;
import com.Tienda.TiendaVinilos.model.Vinilo;
import com.Tienda.TiendaVinilos.service.ViniloServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vinilo")
public class CVinilo {


    private final ViniloServiceImpl viniloService;

    @Autowired
    public CVinilo(ViniloServiceImpl viniloService) {
        this.viniloService = viniloService;
    }

    @GetMapping("/por-genero")
    public Map<String, List<ViniloDTO>> obtenerPorGenero() {
        return viniloService.obtenerVinilosPorGeneroDTO();
    }




    @PostMapping("/crear")
    public ResponseEntity<Vinilo> adicionarVinilo(@RequestBody Vinilo vinilo) throws Exception {
        return ResponseEntity.ok(viniloService.adicionarVinilo(vinilo));
    }

    @GetMapping
    public ResponseEntity<List<Vinilo>> consultarVinilos() {
        return ResponseEntity.ok(viniloService.consultarVinilos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vinilo> consultarViniloPorId(@PathVariable Integer id) throws Exception {
        return ResponseEntity.ok(viniloService.consultarViniloPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vinilo> actualizarVinilo(
            @PathVariable Integer id,
            @RequestBody Vinilo vinilo
    ) throws Exception {
        return ResponseEntity.ok(viniloService.actualizarVinilo(id, vinilo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVinilo(@PathVariable Integer id) throws Exception {
        viniloService.eliminarVinilo(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/validar-stock")
    public ResponseEntity<?> validarStock(@RequestBody List<DetallePedidoDTO> detalles) {
        List<String> errores = new ArrayList<>();

        for (DetallePedidoDTO detalle : detalles) {
            try {
                Vinilo vinilo = viniloService.consultarViniloPorId(detalle.getViniloId());
                if (vinilo.getStock() < detalle.getCantidad()) {
                    errores.add("Stock insuficiente para: " + vinilo.getTitulo());
                }
            } catch (Exception e) {
                errores.add("Vinilo con ID " + detalle.getViniloId() + " no encontrado");
            }
        }

        if (!errores.isEmpty()) {
            return ResponseEntity.badRequest().body(errores);
        }

        return ResponseEntity.ok().build();
    }
}
