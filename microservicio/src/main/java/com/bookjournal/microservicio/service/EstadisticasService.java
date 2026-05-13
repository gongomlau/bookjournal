package com.bookjournal.microservicio.service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookjournal.microservicio.model.Book;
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

        // Obtener lecturas reales
        List<Reading> readings = repository.findAll();

        // Validación
        if (readings.isEmpty()) {

            throw new RuntimeException("No existen lecturas registradas");
        }

        // ==============================
        // TOTAL LIBROS
        // ==============================

        int totalLibros = readings.size();

        // ==============================
        // MEDIA PUNTUACIÓN
        // ==============================

        double sumaPuntuaciones = 0;

        for (Reading reading : readings) {

            sumaPuntuaciones += reading.getRating();
        }

        double mediaPuntuacion = sumaPuntuaciones / totalLibros;

        // ==============================
        // GÉNERO MÁS LEÍDO
        // ==============================

        // Guarda cantidad de veces que aparece cada género
        Map<String, Integer> contadorGeneros = new HashMap<>();

        for (Reading reading : readings) {

            // Obtener libro relacionado
            Book book = reading.getBook();

            // Obtener género
            String genero = book.getGenre();

            // Si el género ya existe, sumar 1
            if (contadorGeneros.containsKey(genero)) {

                contadorGeneros.put(
                    genero,
                    contadorGeneros.get(genero) + 1
                );
            } else {

                // Si no existe, empezar en 1
                contadorGeneros.put(genero, 1);
            }
        }

        // Buscar género más leído
        String generoMasLeido = "";

        int maximo = 0;

        for (String genero : contadorGeneros.keySet()) {

            int cantidad = contadorGeneros.get(genero);

            if (cantidad > maximo) {

                maximo = cantidad;

                generoMasLeido = genero;
            }
        }

        // ==============================
        // RESPUESTA JSON
        // ==============================

        Map<String, Object> response = new HashMap<>();

        response.put("totalLibros", totalLibros);

        response.put("mediaPuntuacion", mediaPuntuacion);

        response.put("generoMasLeido", generoMasLeido);

        return response;
    }

    // Guarda una nueva lectura en la base de datos
    public Reading guardarLectura(Reading reading) {

        return repository.save(reading);
    }
}