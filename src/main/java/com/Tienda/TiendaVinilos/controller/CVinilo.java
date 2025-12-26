package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.model.Vinilo;
import com.Tienda.TiendaVinilos.service.ViniloServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vinilo")
public class CVinilo {

    private final ViniloServiceImpl viniloService;

    public CVinilo(ViniloServiceImpl viniloService) {
        this.viniloService = viniloService;
    }

    @PostMapping("/crear")
    public ResponseEntity<Vinilo> adicionarVinilo(@RequestBody Vinilo vinilo) throws Exception {
        return ResponseEntity.ok(viniloService.adicionarVinilo(vinilo));
    }

    @GetMapping
    public ResponseEntity<List<Vinilo>> consultarVinilos() throws Exception {
        return ResponseEntity.ok(viniloService.consultarVinilos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vinilo> consultarViniloPorId(@PathVariable Integer id) throws Exception {
        return ResponseEntity.ok(viniloService.consultarViniloPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vinilo> actualizarVinilo(
            @PathVariable Integer id,
            @RequestBody Vinilo vinilo) throws Exception {

        return ResponseEntity.ok(viniloService.actualizarVinilo(id, vinilo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVinilo(@PathVariable Integer id) throws Exception {
        viniloService.eliminarVinilo(id);
        return ResponseEntity.noContent().build();
    }
}

