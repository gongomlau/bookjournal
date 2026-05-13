package com.bookjournal.microservicio.controller;

import com.bookjournal.microservicio.service.EstadisticasService;
//import com.bookjournal.microservicio.model.Estadisticas;
import com.bookjournal.microservicio.model.Reading;

import org.springframework.beans.factory.annotation.Autowired;
// Con * para evitar importaciones innecesarias (GetMApping, PostMapping, RequestBody, RestController)
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
// Controlador REST
@RestController
public class EstadisticasController {
    // ===== EJERCICIO 1 =====
    // Endpoint básico con datos dummy

    /* 
    @GetMapping("/estadisticas")
    public Map<String, Object> obtenerEstadisticas() {

        // Datos simulados (dummy)
        Estadisticas stats = new Estadisticas(8, 4.3);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Estadísticas obtenidas correctamente");
        response.put("data", stats);

        return response;
    }
    */ 

    // ===== EJERCICIO 3 =====
    // Endpoint que obtiene datos reales de la base de datos. Persistencia de datos

    // Conecta automáticamente con el service
    @Autowired
    private EstadisticasService service;

    // GET -> obtener estadísticas
    @GetMapping("/estadisticas")
    public Map<String, Object> obtenerEstadisticas() {
        try {

            return service.obtenerEstadisticas();

        } catch (Exception e) {

            Map<String, Object> error = new HashMap<>();

            error.put("status", "error");
            error.put("message", e.getMessage());

            return error;
        }
    }

    // POST -> guardar nueva lectura
    @PostMapping("/lecturas")
    public Object guardarLectura(
            @RequestBody Reading reading) {

        try {

            // Validación simple
            if (reading.getRating() < 1 ||
                reading.getRating() > 5) {

                Map<String, Object> error = new HashMap<>();

                error.put("status", "error");
                error.put("message",
                        "La puntuación debe estar entre 1 y 5");

                return error;
            }

            // Guarda en la BD
            return service.guardarLectura(reading);

        } catch (Exception e) {

            Map<String, Object> error = new HashMap<>();

            error.put("status", "error");
            error.put("message", e.getMessage());

            return error;
        }
    }

}