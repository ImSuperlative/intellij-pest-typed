<?php

use App\Models\Employee;

expect(Employee::first())
    ->toBeInstanceOf(Employee::class)
    ->first_name
    ->toBeString()
    ->email
    ->toBe<caret>String();