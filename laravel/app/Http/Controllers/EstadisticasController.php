<?php

namespace App\Http\Controllers;

use Illuminate\Support\Facades\Http;

<?php

namespace App\Http\Controllers;

use Illuminate\Support\Facades\Http;

class EstadisticasController extends Controller
{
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
}