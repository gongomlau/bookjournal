<?php

namespace App\Http\Controllers;

use Illuminate\Support\Facades\Http;
use Illuminate\Http\Request;

class EstadisticasController extends Controller
{
    // ======================================
    // Obtener estadísticas
    // ======================================
    public function index()
    {
        try {

            $response = Http::get('http://localhost:8080/estadisticas');
            // Verificar si la respuesta del microservicio es exitosa
            if ($response->failed()) {

                return response()->json([
                    'error' => 'Error en el microservicio'
                ], 500);

            }
            // Devolver la respuesta del microservicio al cliente
            return response()->json($response->json());
            
        // Capturar cualquier excepción que ocurra durante la solicitud HTTP
        } catch (\Exception $e) {

            return response()->json([
                'error' => 'No se pudo conectar con el microservicio'
            ], 500);

        }
    }

    // ======================================
    // Guardar lectura
    // ======================================

    public function store(Request $request)
    {
        try {

            $response = Http::post(
                'http://localhost:8080/lecturas',
                $request->all()
            );

            return response()->json(
                $response->json()
            );

        } catch (\Exception $e) {

            return response()->json([
                'status' => 'error',
                'message' =>
                    'No se pudo conectar con el microservicio'
            ], 500);
        }
    }
}