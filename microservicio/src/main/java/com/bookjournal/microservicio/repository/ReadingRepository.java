package com.bookjournal.microservicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookjournal.microservicio.model.Reading;

// JpaRepository permite guardar y consultar datos automáticamente
public interface ReadingRepository
        extends JpaRepository<Reading, Long> {

}