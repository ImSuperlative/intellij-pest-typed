<?php

use App\Models\Employee;

expect(Employee::first())
    ->dump()
    ->first_na<caret>me;