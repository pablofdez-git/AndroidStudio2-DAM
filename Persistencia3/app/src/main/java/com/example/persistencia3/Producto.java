package com.example.persistencia3;

import android.graphics.Bitmap;

public class Producto {

    int id;
    String nombre;
    double precio;
    int categoriaID;
    String imagen;

    public Producto() {
    }

    public Producto(int id, String nombreProducto, String imagen) {
        this.id = id;
        this.nombre = nombreProducto;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }



    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", categoriaID=" + categoriaID +
                ", imagen=" + imagen +
                '}';
    }
}
