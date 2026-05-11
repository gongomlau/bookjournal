package com.bookjournal.microservicio.model;


// Clase sencilla para estadísticas dummy
public class Estadisticas {

    // Total libros leídos
    private int totalLibros;

    // Media puntuación
    private double mediaPuntuacion;


    // Constructor
    public Estadisticas(int totalLibros, double mediaPuntuacion) {

        this.totalLibros = totalLibros;

        this.mediaPuntuacion = mediaPuntuacion;
    }


    // ===== GETTERS =====

    public int getTotalLibros() {
        return totalLibros;
    }

    public double getMediaPuntuacion() {
        return mediaPuntuacion;
    }
}
