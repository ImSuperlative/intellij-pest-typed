<?php

use App\Models\Employee;

expect(Employee::first())
    ->scoped(function ($emplo<caret>yee) {});