package com.viajes.trips.models;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
@Entity
@Table(name = "trips")

public class Trip {
	@Id

    private Long id;
    private String destino;
    private Double precio;
    private Integer duracionDias;

    private String imagen;
    @ManyToOne
    private Categoria categoria;
    
    private String descripcion;
    private String fecha;

    // Constructor vacío
    public Trip() {
    }

    // Constructor completo
    public Trip(Long id, String destino, Double precio, Integer duracionDias,
            String imagen, Categoria categoria, String descripcion, String fecha,
            String estatus, boolean destacado) {

        this.id = id;
        this.destino = destino;
        this.precio = precio;
        this.duracionDias = duracionDias;
        this.imagen = imagen;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estatus = estatus;
        this.destacado = destacado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    private String estatus;
    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }
    private boolean destacado;
    public boolean isDestacado() {
        return destacado;
    }

    public void setDestacado(boolean destacado) {
        this.destacado = destacado;
    }
}