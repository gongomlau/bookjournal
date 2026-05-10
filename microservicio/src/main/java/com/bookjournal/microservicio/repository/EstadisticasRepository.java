package com.bookjournal.microservicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookjournal.microservicio.model.Estadisticas;

// JpaRepository permite guardar y consultar datos automáticamente
public interface EstadisticasRepository
        extends JpaRepository<Estadisticas, Long> {

}