<?php

use App\Models\Employee;

expect(Employee::first())
    ->not
    ->toBeEmpty()
    ->first_na<caret>me;