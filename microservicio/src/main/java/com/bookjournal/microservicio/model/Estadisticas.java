package com.bookjournal.microservicio.model;

public class Estadisticas {

    private int librosLeidos;
    private double mediaPuntuacion;

    public Estadisticas(int librosLeidos, double mediaPuntuacion) {
        this.librosLeidos = librosLeidos;
        this.mediaPuntuacion = mediaPuntuacion;
    }

    public int getLibrosLeidos() {
        return librosLeidos;
    }

    public double getMediaPuntuacion() {
        return mediaPuntuacion;
    }
}