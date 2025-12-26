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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ARTISTA_ID", nullable = false)
    private Artista artista;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "GENERO_ID", nullable = false)
    private Genero genero;

    @JsonIgnore
    @OneToMany(mappedBy = "vinilo", fetch = FetchType.LAZY)
    private List<DetallePedido> detalles = new ArrayList<>();

    public Vinilo() {}

    // Constructor eliminado de validación para permitir POST con JSON
    public Vinilo(String titulo, BigDecimal precio, Integer stock, Artista artista, Genero genero) {
        this.titulo = titulo;
        this.precio = precio;
        this.stock = stock;
        this.artista = artista;
        this.genero = genero;
    }

    // Mantengo tu método sin tocarlo (por si lo usas en el servicio)
    private void validarCampos(String titulo, BigDecimal precio, Integer stock) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (titulo.length() > 150) {
            throw new IllegalArgumentException("El título no debe superar 150 caracteres");
        }

        if (precio == null) {
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio debe ser mayor o igual a 0.0");
        }

        if (stock == null) {
            throw new IllegalArgumentException("El stock no puede ser nulo");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
        }
    }

    // Getters y setters (YA SIN validaciones)
    public Integer getViniloId() { return viniloId; }
    public void setViniloId(Integer viniloId) { this.viniloId = viniloId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }

    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }
}
