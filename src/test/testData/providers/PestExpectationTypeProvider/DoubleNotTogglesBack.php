<?php

use App\Models\Employee;

expect(Employee::first())
    ->not
    ->not
    ->toBe<caret>String();