<?php

use App\Models\Employee;

expect(Employee::first())
    ->dd()
    ->first_na<caret>me;