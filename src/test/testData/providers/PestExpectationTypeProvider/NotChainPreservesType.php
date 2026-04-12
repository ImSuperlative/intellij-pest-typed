<?php

use App\Models\Employee;

expect(Employee::first())
    ->not
    ->toBe<caret>String();