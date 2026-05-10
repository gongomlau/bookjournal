package com.bookjournal.microservicio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookjournal.microservicio.model.Estadisticas;
import com.bookjournal.microservicio.repository.EstadisticasRepository;


// Indica que esta clase es un servicio
@Service
public class EstadisticasService {

    // Conecta automáticamente con el repository
    @Autowired
    private EstadisticasRepository repository;


    // Obtener todas las estadísticas
    public List<Estadisticas> obtenerEstadisticas() {
        return repository.findAll();
    }


    // Guardar estadísticas
    public Estadisticas guardarEstadisticas(Estadisticas estadisticas) {
        return repository.save(estadisticas);
    }
}