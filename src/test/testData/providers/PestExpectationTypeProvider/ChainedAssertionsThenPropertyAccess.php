<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->toBeString()
    ->toBe('test')
    ->ema<caret>il;