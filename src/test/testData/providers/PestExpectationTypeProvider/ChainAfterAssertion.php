<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->toBeString()
    ->ema<caret>il;