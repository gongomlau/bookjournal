package com.bookjournal.microservicio.model;

// Importaciones JPA
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import java.time.LocalDate;


// Esta clase representa la tabla reading de Laravel
@Entity

// Nombre exacto de la tabla
@Table(name = "reading")
public class Reading {

    // Clave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con la tabla book
    @ManyToOne

    // book_id de reading se conecta con id de book
    @JoinColumn(name = "book_id")
    private Book book;


    // Fecha inicio lectura
    private LocalDate start_date;

    // Fecha fin lectura
    private LocalDate end_date;

    // Valoración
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

    public Book getBook() {
        return book;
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