<?php

use App\Models\Employee;

expect(Employee::where('team_id', 1)->get())
    ->toBeCollection()
    ->toHaveCount(2)
    ->sequence(
        fn ($emplo<caret>yee) => $employee->toBeInstanceOf(Employee::class),
        fn ($employee) => $employee->toBeInstanceOf(Employee::class),
    );