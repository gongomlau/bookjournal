package com.bookjournal.microservicio.model;

// Importaciones necesarias para JPA
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


// Esta clase representa una tabla en MySQL
@Entity
public class Estadisticas {

    // Clave primaria autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Número de libros leídos
    private int librosLeidos;

    // Media de puntuaciones
    private double mediaPuntuacion;


    // Constructor vacío obligatorio para JPA
    public Estadisticas() {
    }


    // Constructor normal
    public Estadisticas(int librosLeidos, double mediaPuntuacion) {
        this.librosLeidos = librosLeidos;
        this.mediaPuntuacion = mediaPuntuacion;
    }


    // Getter del id
    public Long getId() {
        return id;
    }


    // Getter librosLeidos
    public int getLibrosLeidos() {
        return librosLeidos;
    }


    // Getter mediaPuntuacion
    public double getMediaPuntuacion() {
        return mediaPuntuacion;
    }
}