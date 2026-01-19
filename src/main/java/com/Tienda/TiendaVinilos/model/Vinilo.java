package com.Tienda.TiendaVinilos.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "VINILO")
public class Vinilo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VINILO_ID")
    private Integer viniloId;

    @Column(name = "TITULO", nullable = false, length = 150)
    private String titulo;

    @Column(name = "PRECIO", nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(name = "STOCK", nullable = false)
    private Integer stock;

    @Column(name = "IMAGEN", length = 255)
    private String imagen;

    /* ===================== RELACIONES ===================== */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ARTISTA_ID", nullable = false)
    private Artista artista;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "GENERO_ID", nullable = false)
    private Genero genero;

    @JsonIgnore
    @OneToMany(mappedBy = "vinilo", fetch = FetchType.LAZY)
    private List<DetallePedido> detalles = new ArrayList<>();

    /* ===================== CONSTRUCTORES ===================== */

    public Vinilo() {}

    public Vinilo(String titulo, BigDecimal precio, Integer stock, String imagen, Artista artista, Genero genero) {
        this.titulo = titulo;
        this.precio = precio;
        this.stock = stock;
        this.imagen = imagen;
        this.artista = artista;
        this.genero = genero;
    }

    /* ===================== VALIDACIÓN ===================== */

    private void validarCampos(String titulo, BigDecimal precio, Integer stock) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (titulo.length() > 150) {
            throw new IllegalArgumentException("El título no debe superar 150 caracteres");
        }
        if (precio == null || precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio debe ser mayor o igual a 0");
        }
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
        }
    }

    /* ===================== GETTERS & SETTERS ===================== */

    public Integer getViniloId() {
        return viniloId;
    }

    public void setViniloId(Integer viniloId) {
        this.viniloId = viniloId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }
}
