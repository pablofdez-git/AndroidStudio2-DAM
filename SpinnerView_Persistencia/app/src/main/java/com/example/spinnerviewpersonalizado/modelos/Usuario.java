package com.example.spinnerviewpersonalizado.modelos;

public class Usuario {

    int id;
    String nombre;
    String contraseña;
    byte[] logo;

    public Usuario(int id, String nombre, String contraseña, byte[] logo) {
        this.id = id;
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.logo = logo;
    }

    public Usuario(String nombre, String contraseña, byte[] logo){
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.logo = logo;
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
    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public byte[] getLogo() {
        return logo;
    }
    public void setLogo(byte[] logo) {
        this.logo = logo;
    }
}
