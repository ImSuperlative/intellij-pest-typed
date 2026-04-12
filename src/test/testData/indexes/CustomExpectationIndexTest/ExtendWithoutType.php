<?php

expect()->extend('toBeAdmin', function () {
    return $this->toBeInstanceOf(\App\Models\User::class);
});