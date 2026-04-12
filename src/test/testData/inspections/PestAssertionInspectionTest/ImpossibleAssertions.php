<?php

class User {
    public string $name;
    public int $age;
    public array $tags;
    public Form $form;
}

class Form {
    public int $id;
    public string $title;
}

// Should warn: User is never a string
expect(new User())-><warning descr="'\User' is never a string">toBeString</warning>();

// Should NOT warn: string is compatible with toBeString
expect(new User())->name->toBeString();

// Should warn: string is never an int
expect(new User())->name-><warning descr="'string' is never an int">toBeInt</warning>();

// Should NOT warn: int is compatible with toBeInt
expect(new User())->age->toBeInt();

// Should NOT warn: not-> negation suppresses
expect(new User())->not->toBeString();

// Should NOT warn: toBeEmpty is always valid
expect(new User())->toBeEmpty();

// Should warn on HOE chain: int is never a string
expect(new User())->age-><warning descr="'int' is never a string">toBeString</warning>();

// Should NOT warn: not after property access
expect(new User())->name->not->toBeInt();

// Should warn: User is never an int
expect(new User())-><warning descr="'\User' is never an int">toBeInt</warning>();

// Should NOT warn: array is compatible with toBeArray
expect(new User())->tags->toBeArray();

// --- and() chain tests ---

// Should NOT warn: ->and() resets the expectation to the new value's type
expect(new User())->tags->toBeArray()->and(new User())->name->toBeString();

// Should warn: after ->and(new User()), type is User, not string
expect('hello')->toBeString()->and(new User())-><warning descr="'\User' is never a string">toBeString</warning>();

// Should NOT warn: ->and() with string value, then toBeString
expect(new User())->toBeObject()->and('hello')->toBeString();

// Should NOT warn: multiple ->and() chains each with correct types
expect(new User())->name->toBeString()->and(new User())->age->toBeInt();

// --- Assertion after HOE property access ---

// Should warn: form is Form (object), never a string
expect(new User())->form-><warning descr="'\Form' is never a string">toBeString</warning>();

// Should NOT warn: form.id is int, toBeInt is compatible
expect(new User())->form->id->toBeInt();

// Should warn: form.title is string, never an int
expect(new User())->form->title-><warning descr="'string' is never an int">toBeInt</warning>();

// --- Deep chain assertions ---

// Should NOT warn: each assertion matches the accessed property type
expect(new User())->name->toBeString()->age->toBeInt();

// Should warn: after ->name->toBeString(), ->age resolves from User, age is int
expect(new User())->name->toBeString()->age-><warning descr="'int' is never a string">toBeString</warning>();

// --- not suppresses warning ---

// Should NOT warn: not-> suppresses on HOE chain too
expect(new User())->form->not->toBeString();

// Should NOT warn: not on deep chain
expect(new User())->name->toBeString()->age->not->toBeString();

// --- Chained assertions on same property (false positive regression) ---

// Should NOT warn: ->toBeBool()->toBeTrue() — bool is compatible with toBeTrue
expect(new User())->form->id->toBeInt()->toBe(42);

// Should NOT warn: chained assertions after property access should check narrowed type
expect(new User())->age->toBeInt()->toBeGreaterThan(0);

// Should NOT warn: bool narrowed by toBeBool, then toBeTrue checks bool (not original class)
expect(new User())->name->toBeString()->toStartWith('A');

// --- Typed array compatibility ---

class Item { public string $label; }
class Container {
    /** @var Item[] */
    public array $items;
}

// Should NOT warn: Item[] is an array
expect(new Container())->items->toBeArray();

// Should NOT warn: Item[] is iterable
expect(new Container())->items->toContain(new Item());

// Should NOT warn: Item[] has count
expect(new Container())->items->toHaveCount(3);

// Should warn: Item[] is never a string
expect(new Container())->items-><warning descr="'\Item[]' is never a string">toBeString</warning>();

// --- Classes implementing/extending compatible types ---

interface Countable {}

class MyCountable implements Countable {}

// Should NOT warn: MyCountable implements \Countable
expect(new MyCountable())->toHaveCount(3);

// Should warn: MyCountable is never a string
expect(new MyCountable())-><warning descr="'\MyCountable' is never a string">toBeString</warning>();

// Should NOT warn: subclass of an object type with toBeInstanceOf
expect(new Form())->toBeInstanceOf(User::class);

// --- Nullable union types ---

class QueryBuilder {}

/**
 * @return QueryBuilder|null
 */
function getBuilder(): ?QueryBuilder { return new QueryBuilder(); }

// Should NOT warn: null in union should be ignored, QueryBuilder is an object
expect(getBuilder())->toBeInstanceOf(QueryBuilder::class);

// Should NOT warn: null should not cause false positive for toBeNull
expect(getBuilder())->toBeNull();
