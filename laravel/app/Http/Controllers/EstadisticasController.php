<?php

namespace App\Http\Controllers;

use Illuminate\Support\Facades\Http;

class EstadisticasController extends Controller
{
    public function index()
    {
        $response = Http::get('http://localhost:8080/estadisticas');

        return response()->json($response->json());
    }
}