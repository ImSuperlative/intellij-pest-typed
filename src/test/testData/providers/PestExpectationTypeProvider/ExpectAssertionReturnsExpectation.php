<?php

use App\Models\Employee;

expect(Employee::first())
    ->toBe<caret>String();