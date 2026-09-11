<?php

// The extend() call sits inside a closure passed to another *method* reference.
// Traversal must descend through `$registrar->register(...)` to reach it.
$registrar->register(function () {
    expect()->extend('toBeNested', function () {
        return $this->toBeInstanceOf(\App\Models\Nested::class);
    });
});
