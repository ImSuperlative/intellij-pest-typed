<?php

/** @pest-type \App\Models\Employee */
expect()->extend('toBeEmployee', function () {
    return $this->toBeInstanceOf(\App\Models\Employee::class);
});