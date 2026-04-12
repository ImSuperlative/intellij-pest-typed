<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\BelongsToMany;
use Illuminate\Database\Eloquent\Relations\HasMany;

class Project extends Model
{
    protected $fillable = [
        'name',
        'code',
        'description',
        'status',
        'starts_at',
        'ends_at',
        'budget',
    ];

    protected $casts = [
        'starts_at' => 'date',
        'ends_at'   => 'date',
        'budget'    => 'decimal:2',
    ];

    /** @return BelongsToMany<Employee, $this, EmployeeProject> */
    public function employees(): BelongsToMany
    {
        return $this->belongsToMany(Employee::class)
            ->using(EmployeeProject::class)
            ->withPivot(['role_on_project', 'hours_allocated', 'joined_at'])
            ->withTimestamps();
    }

    /** @return BelongsToMany<Team, $this> */
    public function teams(): BelongsToMany
    {
        return $this->belongsToMany(Team::class);
    }

    /** @return HasMany<Timesheet, $this> */
    public function timesheets(): HasMany
    {
        return $this->hasMany(Timesheet::class);
    }
}
