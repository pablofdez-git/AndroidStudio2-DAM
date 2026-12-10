package com.mario.datosejemplopersistencia;

import android.graphics.Bitmap;

public class Producto {

    int id;
    String nombre;
    double precio;
    int categoriaID;
    Bitmap imagen;

    public Producto(int id, Bitmap imagen, int categoriaID, double precio, String nombre) {
        this.id = id;
        this.imagen = imagen;
        this.categoriaID = categoriaID;
        this.precio = precio;
        this.nombre = nombre;
    }

    public Producto(String nombre, double precio, int categoriaID, Bitmap imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoriaID = categoriaID;
        this.imagen = imagen;
    }

    public Producto() {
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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCategoriaID() {
        return categoriaID;
    }

    public void setCategoriaID(int categoriaID) {
        this.categoriaID = categoriaID;
    }

    public Bitmap getImagen() {
        return imagen;
    }

    public void setImagen(Bitmap imagen) {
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
