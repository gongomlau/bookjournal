<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Reading extends Model
{
    protected $table = 'reading';
    public $timestamps = false;
    protected $fillable = [
        'book_id',
        'start_date',
        'end_date',
        'rating',
        'comments'
    ];

    public function book()
    {
        return $this->belongsTo(Book::class);
    }
}
