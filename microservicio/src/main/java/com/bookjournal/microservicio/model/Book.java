package com.bookjournal.microservicio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


// Representa la tabla book de Laravel
@Entity
@Table(name = "book")
public class Book {

    // Clave primaria
    @Id
    private Long id;

    // Título del libro
    private String title;

    // Autor
    private String author;

    // Género
    private String genre;

    // Número de páginas
    private int pages;

    // Sinopsis
    private String synopsis;

    // ISBN
    private String isbn;

    // Portada
    private String cover;


    // Constructor vacío obligatorio
    public Book() {
    }


    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPages() {
        return pages;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getCover() {
        return cover;
    }
}
