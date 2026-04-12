<?php

use App\Models\Employee;

expect(Employee::first())
    ->roles
    ->sequence(function ($ro<caret>le) {});