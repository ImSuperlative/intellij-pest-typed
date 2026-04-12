<?php

use App\Models\Employee;
use App\Models\Role;

expect(Employee::first()->roles)
    ->toBeCollection()
    ->toHaveCount(1)
    ->and(Employee::first()->projects)
    ->toBeCollection()
    ->toHaveCount(1)
    ->sequence(
        fn ($pro<caret>ject) => $project->toBeInstanceOf(\App\Models\Project::class),
    );