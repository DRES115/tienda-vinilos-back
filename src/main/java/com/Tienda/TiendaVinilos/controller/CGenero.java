package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.model.Genero;
import com.Tienda.TiendaVinilos.service.GeneroServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/generos")
public class CGenero {

    private final GeneroServiceImpl generoService;

    public CGenero(GeneroServiceImpl generoService) {
        this.generoService = generoService;
    }

    @PostMapping("/crear")
    public ResponseEntity<Genero> adicionarGenero(@RequestBody Genero genero) throws Exception {
        return ResponseEntity.ok(generoService.adicionarGenero(genero));
    }

    @GetMapping
    public ResponseEntity<List<Genero>> obtenerGeneros() throws Exception {
        return ResponseEntity.ok(generoService.consultarGeneros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Genero> obtenerGeneroPorId(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(
                generoService.consultarGeneroPorId(id)
                        .orElseThrow(() -> new Exception("Género no encontrado"))
        );
    }

    @GetMapping("/nombre/{nombreGenero}")
    public ResponseEntity<List<Genero>> obtenerGenerosPorNombre(@PathVariable String nombreGenero) throws Exception {
        return ResponseEntity.ok(generoService.consultarGenerosPorNombre(nombreGenero));
    }

    @GetMapping("/atributos")
    public ResponseEntity<List<Genero>> obtenerGenerosPorAtributos(
            @RequestParam(required = false) String nombreGenero,
            @RequestParam(required = false) Long generoId) throws Exception {
        return ResponseEntity.ok(generoService.consultarGenerosPorAtributos(nombreGenero, generoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Genero> actualizarGenero(@PathVariable Long id, @RequestBody Genero genero) throws Exception {
        return ResponseEntity.ok(generoService.actualizarGenero(id, genero));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarGenero(@PathVariable Long id) throws Exception {
        generoService.eliminarGenero(id);
        return ResponseEntity.noContent().build();
    }
}
