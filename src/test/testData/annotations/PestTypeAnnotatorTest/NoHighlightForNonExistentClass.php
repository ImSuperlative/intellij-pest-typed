<?php

/** @pest-type \App\Models\NonExistentClass */
expect()->extend('toBeNonExistent', function () {});