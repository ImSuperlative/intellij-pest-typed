<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\BelongsTo;
use Illuminate\Database\Eloquent\Relations\BelongsToMany;
use Illuminate\Database\Eloquent\Relations\HasMany;
use Illuminate\Database\Eloquent\Relations\HasOne;

class Employee extends Model
{
    protected $fillable = [
        'team_id',
        'manager_id',
        'first_name',
        'last_name',
        'email',
        'phone',
        'job_title',
        'hired_at',
        'status',
    ];

    protected $casts = [
        'hired_at' => 'date',
    ];

    /** @return BelongsTo<Team, $this> */
    public function team(): BelongsTo
    {
        return $this->belongsTo(Team::class);
    }

    /** @return BelongsTo<Employee, $this> */
    public function manager(): BelongsTo
    {
        return $this->belongsTo(Employee::class, 'manager_id');
    }

    /** @return HasMany<Employee, $this> */
    public function directReports(): HasMany
    {
        return $this->hasMany(Employee::class, 'manager_id');
    }

    /** @return HasOne<Contract, $this> */
    public function contract(): HasOne
    {
        return $this->hasOne(Contract::class);
    }

    /** @return BelongsToMany<Role, $this> */
    public function roles(): BelongsToMany
    {
        return $this->belongsToMany(Role::class);
    }

    /** @return BelongsToMany<Project, $this, EmployeeProject> */
    public function projects(): BelongsToMany
    {
        return $this->belongsToMany(Project::class)
            ->using(EmployeeProject::class)
            ->withPivot(['role_on_project', 'hours_allocated', 'joined_at'])
            ->withTimestamps();
    }

    /** @return HasMany<Timesheet, $this> */
    public function timesheets(): HasMany
    {
        return $this->hasMany(Timesheet::class);
    }

    /** @return HasMany<LeaveRequest, $this> */
    public function leaveRequests(): HasMany
    {
        return $this->hasMany(LeaveRequest::class);
    }

    /** @return \Illuminate\Database\Eloquent\Relations\MorphMany<Equipment, $this> */
    public function equipment(): \Illuminate\Database\Eloquent\Relations\MorphMany
    {
        return $this->morphMany(Equipment::class, 'assignable');
    }
}
