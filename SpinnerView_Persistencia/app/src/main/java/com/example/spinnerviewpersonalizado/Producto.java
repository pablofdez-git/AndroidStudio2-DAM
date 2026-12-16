package com.example.spinnerviewpersonalizado;

import java.util.Arrays;

public class Producto {
    int id;
    String nombre;
    String ruta;
    int usuarioId;
    int usuario_imagenId;

    public Producto(int id, String nombre, String ruta, int usuarioId, int usuario_imagenId) {
        this.id = id;
        this.nombre = nombre;
        this.ruta = ruta;
        this.usuarioId = usuarioId;
        this.usuario_imagenId = usuario_imagenId;
    }

    public Producto(String nombre, String ruta, int usuarioId, int usuario_imagenId) {
        this.nombre = nombre;
        this.ruta = ruta;
        this.usuarioId = usuarioId;
        this.usuario_imagenId = usuario_imagenId;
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

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getUsuario_imagenId() {
        return usuario_imagenId;
    }

    public void setUsuario_imagenId(int usuario_imagenId) {
        this.usuario_imagenId = usuario_imagenId;
    }
}
