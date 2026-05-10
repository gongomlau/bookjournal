package com.bookjournal.microservicio.controller;

import com.bookjournal.microservicio.model.Estadisticas;
import com.bookjournal.microservicio.service.EstadisticasService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//import java.util.HashMap;
//import java.util.Map;
import java.util.List;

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
    public List<Estadisticas> obtenerEstadisticas() {
        return service.obtenerEstadisticas();
    }

    // POST -> guardar estadísticas
    @PostMapping("/estadisticas")
    public Estadisticas guardarEstadisticas(
        @RequestBody Estadisticas estadisticas) {
            return service.guardarEstadisticas(estadisticas);
        }
}