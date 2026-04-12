<?php

use App\Models\Employee;

expect(Employee::first())
    ->not
    ->toBeEmpty()
    ->toBe<caret>String();