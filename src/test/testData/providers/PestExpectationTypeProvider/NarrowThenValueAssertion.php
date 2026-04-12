<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->toBeString()
    ->toB<caret>e('John');