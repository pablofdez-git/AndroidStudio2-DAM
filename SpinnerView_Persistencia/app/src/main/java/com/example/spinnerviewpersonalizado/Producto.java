package com.example.spinnerviewpersonalizado;

import java.util.Arrays;

public class Producto {
    String nombre;
    String descripcion;
    double precio;
    int imagenes;

    public Producto(String nombre, String descripcion, double precio, int imagenes) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagenes = imagenes;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getImagenes() {
        return imagenes;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", imagenes=" + imagenes +
                '}';
    }
}
