<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\BookController;
use App\Http\Controllers\ReadingController;
use App\Http\Controllers\EstadisticasController;

// Rutas para BOOKS
Route::get('/books', [BookController::class, 'index']);
Route::get('/books/{id}', [BookController::class, 'show']);
Route::post('/books', [BookController::class, 'store']);
Route::put('/books/{id}', [BookController::class, 'update']);
Route::delete('/books/{id}', [BookController::class, 'destroy']);

// Rutas para READINGS
Route::get('/readings', [ReadingController::class, 'index']);
Route::get('/readings/{id}', [ReadingController::class, 'show']);
Route::post('/readings', [ReadingController::class, 'store']);
Route::put('/readings/{id}', [ReadingController::class, 'update']);
Route::delete('/readings/{id}', [ReadingController::class, 'destroy']);

// Ruta personalizada
Route::get('/books/{id}/readings', [BookController::class, 'readings']);

// Ruta para estadísticas
Route::get('/estadisticas', [EstadisticasController::class, 'index']);

// Ruta para registrar una nueva lectura desde microservicio (lectura de un libro)
Route::post('/lecturas', [EstadisticasController::class, 'store']);