<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->toBeString()
    ->email
    ->toBeString()
    ->job_tit<caret>le;