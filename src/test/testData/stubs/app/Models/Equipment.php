<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\MorphTo;

class Equipment extends Model
{
    protected $fillable = [
        'name',
        'serial_number',
        'category',
        'status',
        'assignable_id',
        'assignable_type',
        'purchased_at',
        'purchase_price',
    ];

    protected $casts = [
        'purchased_at'   => 'date',
        'purchase_price' => 'decimal:2',
    ];

    /** @return MorphTo<Employee, $this> */
    public function assignable(): MorphTo
    {
        return $this->morphTo();
    }
}
