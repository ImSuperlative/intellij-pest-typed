<?php

use App\Models\Employee;

expect(Employee::first())
    ->timesheets
    ->cou<caret>nt();