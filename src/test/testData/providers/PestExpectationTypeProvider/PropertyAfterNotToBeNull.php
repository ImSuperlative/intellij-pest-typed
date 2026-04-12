<?php

use App\Models\Employee;

expect(Employee::first())
    ->contract
    ->not
    ->toBeNull()
    ->first_na<caret>me;