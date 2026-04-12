<?php

use App\Models\Employee;

expect(Employee::first())
    ->roles
    ->each(function ($ro<caret>le) {});