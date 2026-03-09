<?php

namespace Pest {

    /**
     * @template TValue
     */
    class Expectation
    {
        /** @var TValue */
        public $value;

        /** @var Expectation<TValue> */
        public Expectation $not;

        /**
         * @param mixed $expected
         * @return self
         */
        public function toBe($expected): self {}

        /** @return self */
        public function toEqual($expected): self {}

        /** @return self */
        public function toBeString(): self {}

        /** @return self */
        public function toBeInt(): self {}

        /** @return self */
        public function toBeFloat(): self {}

        /** @return self */
        public function toBeBool(): self {}

        /** @return self */
        public function toBeNull(): self {}

        /** @return self */
        public function toBeArray(): self {}

        /** @return self */
        public function toBeObject(): self {}

        /** @return self */
        public function toBeCallable(): self {}

        /** @return self */
        public function toBeNumeric(): self {}

        /** @return self */
        public function toBeEmpty(): self {}

        /** @return self */
        public function toBeTrue(): self {}

        /** @return self */
        public function toBeFalse(): self {}

        /** @return self */
        public function toBeInstanceOf(string $class): self {}

        /** @return self */
        public function toStartWith(string $expected): self {}

        /** @return self */
        public function toEndWith(string $expected): self {}

        /** @return self */
        public function toContain($needle): self {}

        /** @return self */
        public function toHaveCount(int $count): self {}

        /** @return self */
        public function toHaveLength(int $length): self {}

        /** @return self */
        public function toHaveProperty(string $name, $value = null): self {}

        /** @return self */
        public function toHaveKey($key): self {}

        /** @return self */
        public function toMatch(string $pattern): self {}

        /** @return self */
        public function toMatchArray(array $array): self {}

        /** @return self */
        public function toThrow($exception = null, string $message = null): self {}

        /** @return self */
        public function toBeJson(): self {}

        /** @return self */
        public function toBeGreaterThan($expected): self {}

        /** @return self */
        public function toBeLessThan($expected): self {}

        /**
         * @param \Closure $callback
         * @return self
         */
        public function scoped(\Closure $callback): self {}

        /**
         * @param \Closure ...$callbacks
         * @return self
         */
        public function sequence(\Closure ...$callbacks): self {}

        /**
         * @param \Closure $callback
         * @return self
         */
        public function each(\Closure $callback): self {}

        /** @return self */
        public function and($value = null): self {}

        /** @return self */
        public function dd(): self {}

        /** @return self */
        public function dump(): self {}

        /**
         * @return Expectations\HigherOrderExpectation
         */
        public function __get(string $name) {}

        /**
         * @return Expectations\HigherOrderExpectation
         */
        public function __call(string $name, array $arguments) {}
    }
}

namespace Pest\Expectations {

    use Pest\Expectation;

    /**
     * @template TOriginalValue
     * @template TValue
     */
    class HigherOrderExpectation
    {
        /** @var TOriginalValue */
        public $original;

        /** @var TValue */
        public $value;

        /**
         * @return self
         */
        public function __get(string $name) {}

        /**
         * @return self
         */
        public function __call(string $name, array $arguments) {}

        /**
         * @param \Closure $callback
         * @return self
         */
        public function scoped(\Closure $callback): self {}
    }
}

namespace Illuminate\Database\Eloquent {

    class Model {
        /** @var string|int|null */
        public $id;
    }

    /**
     * @template TModel of Model
     */
    abstract class Factory {
        /**
         * @return \Illuminate\Database\Eloquent\Collection<int, TModel>|TModel
         */
        public function create($attributes = []) {}

        /**
         * @return static
         */
        public function has(self $factory) {}

        /**
         * @return static
         */
        public function for($factory) {}

        /**
         * @return static
         */
        public function count(int $count) {}
    }

    /**
     * @template TKey of array-key
     * @template TModel
     * @extends \Illuminate\Support\Collection<TKey, TModel>
     */
    class Collection {}
}

namespace Illuminate\Support {

    /**
     * @template TKey of array-key
     * @template TValue
     */
    class Collection {}
}

namespace Illuminate\Database\Eloquent\Factories {

    trait HasFactory {
        /**
         * @return \Illuminate\Database\Eloquent\Factory
         */
        public static function factory() {}
    }
}

namespace {
    /**
     * @template TValue
     * @param TValue $value
     * @return \Pest\Expectation<TValue>
     */
    function expect($value): \Pest\Expectation {}
}
