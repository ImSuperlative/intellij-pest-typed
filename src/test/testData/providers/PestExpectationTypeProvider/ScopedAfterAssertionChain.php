<?php

use App\Models\Employee;

expect(Employee::first())
    ->first_name
    ->toBeString()
    ->team
    ->scoped(function ($te<caret>am) {});