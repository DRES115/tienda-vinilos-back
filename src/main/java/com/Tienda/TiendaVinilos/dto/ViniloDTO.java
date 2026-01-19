package com.Tienda.TiendaVinilos.dto;

import java.math.BigDecimal;

public class ViniloDTO {

    private Integer viniloId;
    private String titulo;
    private BigDecimal precio;
    private Integer stock;
    private String artista;
    private String genero;
    private String imagen;

    // Getters y Setters

    public String getImagen() {return imagen;}
    public void setImagen(String imagen) {this.imagen = imagen;}

    public Integer getViniloId() { return viniloId; }
    public void setViniloId(Integer viniloId) { this.viniloId = viniloId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
