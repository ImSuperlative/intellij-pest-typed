<?php

use App\Models\Employee;

expect(Employee::first()->contract)
    ->not
    ->toBe<caret>Null();