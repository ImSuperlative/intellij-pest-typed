<?php

use App\Models\Employee;

expect(Employee::first())
    ->toBeInstanceOf(Employee::class)
    ->first_na<caret>me;