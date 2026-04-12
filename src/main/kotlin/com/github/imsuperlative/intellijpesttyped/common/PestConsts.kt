package com.github.imsuperlative.intellijpesttyped.common

const val EXPECTATION_FQN = "\\Pest\\Expectation"
const val HIGHER_ORDER_FQN = "\\Pest\\Expectations\\HigherOrderExpectation"

val ASSERTION_METHODS: Set<String> =
    setOf(
        // Equality & comparison
        "toBe",
        "toEqual",
        "toEqualCanonicalizing",
        "toEqualWithDelta",
        // Boolean
        "toBeTrue",
        "toBeFalse",
        "toBeTruthy",
        "toBeFalsy",
        // Type assertions
        "toBeString",
        "toBeInt",
        "toBeFloat",
        "toBeBool",
        "toBeNull",
        "toBeNumeric",
        "toBeObject",
        "toBeArray",
        "toBeCallable",
        "toBeIterable",
        "toBeScalar",
        "toBeResource",
        "toBeInstanceOf",
        "toBeJson",
        "toBeNan",
        "toBeFinite",
        "toBeInfinite",
        "toBeEmpty",
        "toBeDigits",
        "toBeList",
        "toBeSlug",
        // Numeric comparison
        "toBeGreaterThan",
        "toBeGreaterThanOrEqual",
        "toBeLessThan",
        "toBeLessThanOrEqual",
        "toBeBetween",
        // String assertions
        "toStartWith",
        "toEndWith",
        "toMatch",
        "toBeUppercase",
        "toBeLowercase",
        "toBeAlpha",
        "toBeAlphaNumeric",
        "toBeSnakeCase",
        "toBeKebabCase",
        "toBeCamelCase",
        "toBeStudlyCase",
        "toBeUrl",
        "toBeUuid",
        // Container assertions
        "toContain",
        "toContainEqual",
        "toContainOnlyInstancesOf",
        "toHaveCount",
        "toHaveLength",
        "toHaveSameSize",
        "toHaveKey",
        "toHaveKeys",
        "toHaveProperty",
        "toHaveProperties",
        "toHaveSnakeCaseKeys",
        "toHaveKebabCaseKeys",
        "toHaveCamelCaseKeys",
        "toHaveStudlyCaseKeys",
        // Structural matching
        "toMatchArray",
        "toMatchObject",
        "toMatchConstraint",
        "toMatchSnapshot",
        "toBeIn",
        // File/directory
        "toBeFile",
        "toBeDirectory",
        "toBeReadableFile",
        "toBeReadableDirectory",
        "toBeWritableFile",
        "toBeWritableDirectory",
        // Exception
        "toThrow",
        // Class/interface
        "toHaveMethod",
        "toHaveMethods",
        "toImplement",
    )

val UTILITY_METHODS: Set<String> =
    setOf(
        "scoped",
        "sequence",
        "each",
        "and",
        "dd",
        "ddWhen",
        "ddUnless",
        "dump",
        "json",
        "match",
        "ray",
        "when",
        "unless",
    )

val EXPECTATION_CHAIN_METHODS: Set<String> = ASSERTION_METHODS + UTILITY_METHODS

val CLOSURE_PARAM_METHODS: Set<String> = setOf("scoped", "each", "sequence")

fun isIteratingMethod(name: String): Boolean = name == "each" || name == "sequence"
