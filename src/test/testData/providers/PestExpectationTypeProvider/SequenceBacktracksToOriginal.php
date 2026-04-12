<?php

use App\Models\Employee;

expect(Employee::first())
    ->roles
    ->sequence(function ($role) {})
    ->first_na<caret>me;