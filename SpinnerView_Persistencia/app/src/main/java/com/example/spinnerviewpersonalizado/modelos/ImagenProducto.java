package com.example.spinnerviewpersonalizado.modelos;

public class ImagenProducto {

    int id;
    byte [] imagen;

    public ImagenProducto(int id, byte[] imagen) {
        this.id = id;
        this.imagen = imagen;
    }

    public ImagenProducto(byte[] imagen) {
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public void setImagen(byte[] imagen) {
        this.imagen = imagen;
    }
}
