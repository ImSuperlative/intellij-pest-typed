<?php

use App\Models\Employee;
use App\Models\Contract;

expect(Employee::first()->contract)
    ->toBeInstanceOf(Contract::class)
    ->type
    ->toBeString()
    ->toBe('permanent')
    ->currency
    ->toBeString()
    ->toBe('USD')
    ->salary
    ->toBeNumeric()
    ->and(Employee::count())
    ->toBeInt()
    ->toB<caret>e(1);