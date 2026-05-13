package com.bookjournal.microservicio.model;


// Clase sencilla para estadísticas dummy
public class Estadisticas {

    // Total libros leídos
    private int totalLibros;

    // Media puntuación
    private double mediaPuntuacion;

    // Genero más leido

    private String generoMasLeido;


    // Constructor
    public Estadisticas(int totalLibros, double mediaPuntuacion, String generoMasLeido) {

        this.totalLibros = totalLibros;

        this.mediaPuntuacion = mediaPuntuacion;

        this.generoMasLeido = generoMasLeido; 
    }


    // ===== GETTERS =====

    public int getTotalLibros() {
        return totalLibros;
    }

    public double getMediaPuntuacion() {
        return mediaPuntuacion;
    }

    public String getGeneroMasLeido() {
        return generoMasLeido;
    }
}
