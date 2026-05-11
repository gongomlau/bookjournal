package com.bookjournal.microservicio.service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookjournal.microservicio.model.Reading;
import com.bookjournal.microservicio.repository.ReadingRepository;


// Servicio encarghado de calcular y gestionar las estadísticas de lectura, como el número total de libros leídos, 
// el tiempo total dedicado a la lectura, etc.
@Service
public class EstadisticasService {

    // Conecta con la tabla readings
    @Autowired
    private ReadingRepository repository;


    // Método para calcular estadísticas
    public Map<String, Object> obtenerEstadisticas() {

        // Obtener todas las lecturas
        List<Reading> readings = repository.findAll();

            if (readings.isEmpty()) {

                throw new RuntimeException("No existen lecturas registradas");
        }

        // Total libros leídos
        int totalLibros = readings.size();

        // Calcular media puntuación
        double sumaPuntuaciones = 0;

        for (Reading reading : readings) {

            sumaPuntuaciones += reading.getRating();
        }

        double mediaPuntuacion = 0;

        if (totalLibros > 0) {

            mediaPuntuacion = sumaPuntuaciones / totalLibros;
        }

        // Crear respuesta JSON
        Map<String, Object> response = new HashMap<>();

        response.put("totalLibros", totalLibros);
        response.put("mediaPuntuacion", mediaPuntuacion);

        return response;
    }
}