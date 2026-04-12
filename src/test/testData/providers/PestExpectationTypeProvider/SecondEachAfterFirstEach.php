<?php

use App\Models\Employee;

expect(Employee::first())
    ->roles->each(function ($role) {})
    ->projects->each(function ($pro<caret>ject) {});