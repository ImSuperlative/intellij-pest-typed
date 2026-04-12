<?php

use App\Models\Employee;
use App\Models\Team;

expect(new Team())
    ->toBeInstanceOf(Team::class)
    ->and(Employee::first())
    ->first_na<caret>me;