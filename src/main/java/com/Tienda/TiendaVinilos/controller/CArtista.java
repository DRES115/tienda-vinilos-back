package com.Tienda.TiendaVinilos.controller;

import com.Tienda.TiendaVinilos.model.Artista;
import com.Tienda.TiendaVinilos.service.ArtistaServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class CArtista {

    private final ArtistaServiceImpl artistaService;

    public CArtista(ArtistaServiceImpl artistaService) {
        this.artistaService = artistaService;
    }

    @PostMapping("/crear")
    public ResponseEntity<Artista> adicionar(@RequestBody Artista artista) {
        return ResponseEntity.ok(artistaService.adicionarArtista(artista));
    }

    @GetMapping
    public ResponseEntity<List<Artista>> consultarTodos() {
        return ResponseEntity.ok(artistaService.consultarArtistas());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Artista> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(artistaService.consultarArtistaPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Artista>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(artistaService.buscarPorNombre(nombre));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artista> actualizar(
            @PathVariable Long id,
            @RequestBody Artista artista) {

        return ResponseEntity.ok(artistaService.actualizarArtista(id, artista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        artistaService.eliminarArtista(id);
        return ResponseEntity.noContent().build();
    }
}
