package com.bookjournal.microservicio.controller;

import com.bookjournal.microservicio.model.Estadisticas;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class EstadisticasController {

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
}