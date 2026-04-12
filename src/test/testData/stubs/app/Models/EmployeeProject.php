<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Relations\BelongsTo;
use Illuminate\Database\Eloquent\Relations\Pivot;

class EmployeeProject extends Pivot
{
    protected $table = 'employee_project';

    public $incrementing = true;

    protected $fillable = [
        'employee_id',
        'project_id',
        'role_on_project',
        'hours_allocated',
        'joined_at',
    ];

    protected $casts = [
        'hours_allocated' => 'decimal:2',
        'joined_at'       => 'date',
    ];

    /** @return BelongsTo<Employee, $this> */
    public function employee(): BelongsTo
    {
        return $this->belongsTo(Employee::class);
    }

    /** @return BelongsTo<Project, $this> */
    public function project(): BelongsTo
    {
        return $this->belongsTo(Project::class);
    }
}
