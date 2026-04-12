<?php

use App\Models\Employee;
use App\Models\Team;

expect('hello')
    ->toBeString()
    ->and(Employee::first())
    ->first_name
    ->toBeString()
    ->and(new Team())
    ->na<caret>me;