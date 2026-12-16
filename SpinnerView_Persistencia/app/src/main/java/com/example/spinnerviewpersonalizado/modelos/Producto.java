package com.example.spinnerviewpersonalizado.modelos;

public class Producto {
    int id;
    String nombre;
    String descripcion;
    double precio;
    String ruta;
    int usuarioId;
    int imagenId;

    public Producto(int id, String nombre, String descripcion, double precio, String ruta, int usuarioId, int imagenId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.ruta = ruta;
        this.usuarioId = usuarioId;
        this.imagenId = imagenId;
    }

    public Producto(String nombre, String descripcion, double precio, String ruta, int usuarioId, int imagenId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.ruta = ruta;
        this.usuarioId = usuarioId;
        this.imagenId = imagenId;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getImagenId() {
        return imagenId;
    }

    public void setImagenId(int imagenId) {
        this.imagenId = imagenId;
    }
}
