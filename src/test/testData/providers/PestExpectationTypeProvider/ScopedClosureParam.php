<?php

use App\Models\Employee;

expect(Employee::first())
    ->team
    ->scoped(function ($te<caret>am) {});