<?php

namespace App\Http\Controllers;

use App\Models\Book;

use Illuminate\Http\Request;

class BookController extends Controller
{
    /**
     * Mostrar una lista de todos los libros en la base de datos.
     */
    public function index()
    {
        $books = Book::all(); // Obtener todos los libros de la base de datos

        // Devolver una respuesta JSON con los libros
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Libros cargados correctamente',
            'data' => $books
        ], 200);
    }

    /**
     * Crear un nuevo libro en la base de datos.
     */
    public function store(Request $request)
    {
        // Validar los datos de entrada
        $validated = $request->validate([
            'title' => 'required|string|max:255',
            'author' => 'required|string|max:255',
            'genre' => 'nullable|string|max:255',
            'pages' => 'nullable|integer',
            'synopsis' => 'nullable|string',
            'isbn' => 'nullable|string|max:20',
            'cover' => 'nullable|string|max:255'
        ]);

        $book = Book::create($validated); // Crear un nuevo libro con los datos validados
        // Devolver una respuesta JSON con el libro creado
        return response()->json([
            'status' => 'success',
            'code' => 201,
            'message' => 'Libro creado correctamente',
            'data' => $book
        ], 201);
    }

    /**
     * Mostrar un libro específico por su ID.
     */
    public function show(string $id)
    {
        $book = Book::find($id); // Buscar el libro por su ID

        if (!$book) {
            // Devolver una respuesta JSON indicando que el libro no fue encontrado
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Libro no encontrado'
            ], 404);
        }
        // Devolver una respuesta JSON con el libro encontrado
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Libro encontrado',
            'data' => $book
        ], 200);
        
    }

    /**
     * Actualizar un libro existente en la base de datos.
     */
    public function update(Request $request, string $id)
    {
        $book = Book::find($id); // Buscar el libro por su ID

        // Si el libro no existe, devolver una respuesta JSON indicando que no fue encontrado
        if (!$book) {
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Libro no encontrado'
            ], 404);
        }
        // Validar los datos de entrada
        $validated = $request->validate([
            'title' => 'sometimes|required|max:255',
            'author' => 'sometimes|required|max:255',
            'genre' => 'nullable|max:100',
            'pages' => 'nullable|integer',
            'synopsis' => 'nullable|max:255',
            'isbn' => 'nullable|max:20',
            'cover' => 'nullable|max:255'
        ]);
        //
        $book->update($validated);
        // Devolver una respuesta JSON con el libro actualizado
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Libro actualizado correctamente',
            'data' => $book
        ], 200);
    }

    /**
     * Borrar un libro.
     */
    public function destroy(string $id)
    {
        // Buscar el libro por su ID
        $book = Book::find($id);
        // Si el libro no existe, devolver una respuesta JSON indicando que no fue encontrado
        if (!$book) {
            return response()->json([
                'status' => 'error',
                'code' => 404,
                'message' => 'Libro no encontrado'
            ], 404);
        }

        $book->delete(); // Eliminar el libro de la base de datos

        // Devolver una respuesta JSON indicando que el libro fue eliminado correctamente
        return response()->json([
            'status' => 'success',
            'code' => 200,
            'message' => 'Libro eliminado correctamente'
        ], 200);
    }
    /**
     * Lecturas de un libro
     */
    public function readings($id)
{
    $book = Book::find($id);

    if (!$book) {
        return response()->json([
            'status' => 'error',
            'code' => 404,
            'message' => 'Libro no encontrado'
        ], 404);
    }

    $readings = $book->readings;

    return response()->json([
        'status' => 'success',
        'code' => 200,
        'message' => 'Lecturas del libro',
        'data' => $readings
    ], 200);
}
}
