<?php

use App\Models\Employee;

expect(Employee::first())
    ->roles
    ->each(function ($role) {})
    ->first_na<caret>me;