<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->not
    ->toBe<caret>Int();