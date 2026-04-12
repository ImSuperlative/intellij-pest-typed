<?php

use App\Models\Employee;
use App\Models\Contract;

expect(Employee::first())
    ->contract
    ->toBeInstanceOf(Contract::class)
    ->contract
    ->curre<caret>ncy;