# Pest Typed

![Build](https://github.com/ImSuperlative/intellij-pest-typed/workflows/Build/badge.svg)

<!-- Plugin description -->
Deep type intelligence for PestPHP's expectation API in PHPStorm.

Without this plugin, PHPStorm loses type information after the first `->` on `expect()`. Property access, method chaining, and closure parameters all show as `mixed`.

## Features

- Type resolution through full `expect()` chains and `HigherOrderExpectation`
- Closure parameter inference for `scoped()`, `each()`, and `sequence()`
- Inlay hints for closure parameters showing inferred types
- Impossible assertion inspection — warns when an assertion can never pass
- Custom expectation support via `expect()->extend()` with optional `@pest-type` narrowing
- SPX profile runner action for running Pest tests with profiling enabled

---

### Type Resolution Through Chains

Pest Typed tracks types through the full `expect()` chain:

![Pest Typed Example](.github/assets/Pest-Typed.png)

### Closure Parameter Inference

Closure parameters in `scoped()`, `each()`, and `sequence()` are inferred as `Expectation<TValue>` with the correct generic type:

- `scoped()` — receives the current value type
- `each()` / `sequence()` — extracts the element type from arrays (`LineItem[]` -> `LineItem`) and collections (`Collection<int, LineItem>` -> `LineItem`)

### Impossible Assertion Inspection

Flags assertion methods that will always fail at runtime:

```php
// Warning: 'Order' is never a string
expect($order)->toBeString();

// Warning: 'int' is never a string
expect($order)->total->toBeString();

// OK — negation suppresses warning
expect($order)->not->toBeString();
```

### Custom Expectations

Custom expectations registered via `expect()->extend()` are automatically indexed and supported in chains:

```php
expect()->extend('toBeShipped', fn () => $this
  ->toBeInstanceOf(Order::class)
  ->status->toBe('shipped'));

// works — TValue preserved
expect($order)
  ->toBeShipped()
  ->total
  ->toBeGreaterThan(0);
```

To enable **type narrowing** for a custom expectation, add a `@pest-type` annotation:

```php
/** @pest-type Order */
expect()->extend('toBeShipped', fn () => $this
  ->toBeInstanceOf(Order::class)
  ->status->toBe('shipped'));


expect($model)
  // narrows $model to Order
  ->toBeShipped()
  // ->total resolves as int
  ->total->toBeInt();
```

Without `@pest-type`, the original type is preserved (no narrowing). The annotation only applies to the immediately following `extend()` call.

## Known Limitations

### Factory `mixed` Type

PHPStorm can lose track of generic types on complex factory chains (e.g., with `->for()`, `->has()`), falling back to `mixed`. The plugin intercepts `expect()` and resolves the argument types directly, but PHPStorm's own `mixed` will still appear alongside them in the tooltip. To get rid of it:

1. Start with `toBeInstanceOf()` to narrow the type:

```php
expect($order)
  ->toBeInstanceOf(Order::class)
  ->id->toBeInt()
  ->status->toBeString();
```

2. Add a `@var` annotation to the variable:

```php
/** @var Order $order */
$order = Order::factory()->for(Team::factory())->create();

expect($order)
  ->id->toBeInt()
  ->status->toBeString();
```

### Method Name Collision

If the `expect()` value defines a method with the same name as a Pest assertion (e.g., `toBeString()`), PHPStorm may navigate to that method instead of Pest's.
<!-- Plugin description end -->

## Installation

- Using the IDE built-in plugin system:

  <kbd>Settings/Preferences</kbd> > <kbd>Plugins</kbd> > <kbd>Marketplace</kbd> > <kbd>Search for "Pest Typed"</kbd> >
  <kbd>Install</kbd>

## Compatibility

- PHPStorm 2025.3+
- PestPHP 2.x / 3.x / 4.x
- PHP 8.1+

## License

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://github.com/ImSuperlative/intellij-pest-typed/blob/main/LICENSE)
