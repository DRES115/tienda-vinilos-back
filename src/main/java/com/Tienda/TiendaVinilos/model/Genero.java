package com.Tienda.TiendaVinilos.model;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "GENERO")
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GENERO_ID")
    private Long generoId;

    @Column(name = "NOMBRE_GENERO", nullable = false, length = 50)
    private String nombreGenero;

    @JsonIgnore
    @OneToMany(mappedBy = "genero", fetch = FetchType.LAZY)
    private List<Vinilo> vinilos = new ArrayList<>();

    public Genero() {}

    public Long getGeneroId() { return generoId; }
    public void setGeneroId(Long generoId) { this.generoId = generoId; }
    public String getNombreGenero() { return nombreGenero; }
    public void setNombreGenero(String nombreGenero) { this.nombreGenero = nombreGenero; }
    public List<Vinilo> getVinilos() { return vinilos; }
    public void setVinilos(List<Vinilo> vinilos) { this.vinilos = vinilos; }
}
