package com.Tienda.TiendaVinilos.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "ARTISTA")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ARTISTA_ID")
    private Long artistaId;

    @Column(name = "NOMBRE_ARTISTA", nullable = false, length = 100)
    private String nombreArtista;

    @JsonIgnore
    @OneToMany(mappedBy = "artista", fetch = FetchType.LAZY)
    private List<Vinilo> vinilos = new ArrayList<>();

    public Artista() {}

    public Artista(Long artistaId, String nombreArtista, List<Vinilo> vinilos) {
        this.artistaId = artistaId;
        this.nombreArtista = nombreArtista;
        this.vinilos = vinilos;
    }

    public Artista(String nombreArtista) { this.nombreArtista = nombreArtista; }
    public Long getArtistaId() { return artistaId; }
    public void setArtistaId(Long artistaId) { this.artistaId = artistaId; }
    public String getNombreArtista() { return nombreArtista; }
    public void setNombreArtista(String nombreArtista) { this.nombreArtista = nombreArtista; }
    public List<Vinilo> getVinilos() { return vinilos; }
    public void setVinilos(List<Vinilo> vinilos) { this.vinilos = vinilos; }
}
