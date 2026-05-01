<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\BookController;
use App\Http\Controllers\ReadingController;
// Esto crea automáticamente las rutas para index, store, show, update y destroy del recurso "books"
Route::apiResource('books', BookController::class);
// Esto crea automáticamente las rutas para index, store, show, update y destroy del recurso "readings"
Route::apiResource('readings', ReadingController::class); 
// Ruta para obtener las lecturas asociadas a un libro específico
Route::get('/books/{id}/readings', [BookController::class, 'readings']);