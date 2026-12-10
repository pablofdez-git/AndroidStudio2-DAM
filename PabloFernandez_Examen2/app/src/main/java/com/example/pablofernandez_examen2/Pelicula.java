package com.example.pablofernandez_examen2;
public class Pelicula {

    private String titulo;
    private String director;
    private String duracion;

    private float puntuacion;

    private int imagen;

    public Pelicula(String titulo, String director, String duracion, float puntuacion, int imagen) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.puntuacion = puntuacion;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public float getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(float puntuacion) {
        this.puntuacion = puntuacion;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }
}
