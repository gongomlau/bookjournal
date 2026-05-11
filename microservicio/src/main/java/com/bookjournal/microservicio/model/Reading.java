package com.bookjournal.microservicio.model;

// Importaciones necesarias para la entidad Reading

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

// Anotaciones para definir la entidad y la tabla en la base de datos
@Entity
@Table(name = "reading")

public class Reading {
    // Clave primaria
    @Id
    private Long id;

    // ID del libro relacionado
    private Long book_id;

    // Fecha inicio lectura
    private LocalDate start_date;

    // Fecha fin lectura
    private LocalDate end_date;

    // Valoración del libro
    private double rating;

    // Comentarios
    private String comments;


    // Constructor vacío obligatorio
    public Reading() {
    }


    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public Long getBook_id() {
        return book_id;
    }

    public LocalDate getStart_date() {
        return start_date;
    }

    public LocalDate getEnd_date() {
        return end_date;
    }

    public double getRating() {
        return rating;
    }

    public String getComments() {
        return comments;
    }

}
