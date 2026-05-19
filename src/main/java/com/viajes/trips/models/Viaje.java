package com.viajes.trips.models;

public class Viaje {

    private String destino;
    private double precio;
    private int duracionDias;
    private String imagen = "logo.jpg";

    // CONSTRUCTOR 
    public Viaje(String destino, double precio, int duracionDias) {
        this.destino = destino;
        this.precio = precio;
        this.duracionDias = duracionDias;
    }

    // GETTERS Y SETTERS

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}