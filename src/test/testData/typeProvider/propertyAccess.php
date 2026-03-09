<?php

class User {
    public string $name;
    public string $email;
    public int $age;
    public Form $form;
}

class Form {
    public int $id;
    public string $title;
}

// Basic property access on expect()
expect(new User())->name;

// Chain with assertion
expect(new User())->name->toBeString()->email;

// Nested property
expect(new User())->form->id;

// Chain with scoped
expect(new User())->form->scoped(function ($form) {
    $form->id->toBeInt();
});
