<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;

use App\Models\Reading;
use App\Models\Book;

class ReadingController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $readings = Reading::all(); // Obtener todas las lecturas de la base de datos

        // Devolver una respuesta JSON con las lecturas
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Lecturas cargadas correctamente',
            'data' => $readings
        ], 200);
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    
    {
        // Validar los datos de entrada
        $validated = $request->validate([
            'book_id' => 'required|integer',
            'start_date' => 'required|date',
            'end_date' => 'nullable|date|after_or_equal:start_date',
            'rating' => 'nullable|integer|min:1|max:5',
            'comments' => 'nullable|string|max:255'
        ]);
        // Verificar que el libro existe
        $book = Book::find($validated['book_id']);

        if (!$book) {
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'El libro no existe'
            ], 404);
        }
        
        // Crear una nueva lectura con los datos validados

        $reading = Reading::create($validated);

        // Devolver una respuesta JSON con la lectura creada
        return response()->json([
            'status' => 'success',
            'code' => 201,
            'message' => 'Lectura creada correctamente',
            'data' => $reading
        ], 201);
    }


    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $reading = Reading::find($id); // Buscar la lectura por su ID

        if (!$reading) {
            // Devolver una respuesta JSON indicando que la lectura no fue encontrada
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Lectura no encontrada'
            ], 404);
        } 
        // Devolver una respuesta JSON con la lectura encontrada
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Lectura encontrada',
            'data' => $reading
        ], 200);
        
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, string $id)
    {
        $reading = Reading::find($id); // Buscar la lectura por su ID

        if (!$reading) {
            // Devolver una respuesta JSON indicando que la lectura no fue encontrada
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Lectura no encontrada'
            ]);
        }   

        // Validar los datos de entrada
        $validated = $request->validate([
            'book_id' => 'sometimes|integer',
            'start_date' => 'sometimes|date',
            'end_date' => 'nullable|date|after_or_equal:start_date',
            'rating' => 'nullable|integer|min:1|max:5',
            'comments' => 'nullable|string|max:255'
        ]);

        $reading->update($validated); // Actualizar la lectura con los datos validados

        // Devolver una respuesta JSON con la lectura actualizada
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Lectura actualizada correctamente',
            'data' => $reading
        ], 200);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        // Buscar la lectura por su ID
        $reading = Reading::find($id);

        if (!$reading) {
            // Devolver una respuesta JSON indicando que la lectura no fue encontrada
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Lectura no encontrada'
            ], 404);
        }

        $reading->delete(); // Eliminar la lectura
        // Devolver una respuesta JSON indicando que la lectura fue eliminada correctamente
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Lectura eliminada correctamente'
        ], 200);
    }
}
