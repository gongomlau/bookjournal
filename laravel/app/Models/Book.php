<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Book extends Model
{
    protected $table = 'book';
    public $timestamps = false;
    protected $fillable = [
        'title',
        'author',
        'genre',
        'pages',
        'synopsis',
        'isbn',
        'cover'
    ];
    public function readings()
    {
        return $this->hasMany(Reading::class);
    }
}
