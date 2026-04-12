package com.github.imsuperlative.intellijpesttyped

import com.github.imsuperlative.intellijpesttyped.PestAssertionCompatibility.isCompatible
import com.jetbrains.php.lang.psi.resolve.types.PhpType

class PestAssertionCompatibilityTest : PestPluginTestCase() {
    // --- getRule ---

    fun testGetRuleReturnsNullForUnknownMethod() {
        assertNull(PestAssertionCompatibility.getRule("nonExistentMethod"))
    }

    fun testGetRuleReturnsRuleForKnownMethod() {
        val rule = PestAssertionCompatibility.getRule("toBeString")
        assertNotNull(rule)
        assertTrue(PhpType._STRING in rule!!.compatibleTypes)
    }

    // --- isCompatible: type assertions ---

    fun testStringIsCompatibleWithToBeString() {
        assertTrue(isCompatible("toBeString", PhpType.STRING, project))
    }

    fun testIntIsNotCompatibleWithToBeString() {
        assertFalse(isCompatible("toBeString", PhpType.INT, project))
    }

    fun testIntIsCompatibleWithToBeInt() {
        assertTrue(isCompatible("toBeInt", PhpType.INT, project))
    }

    fun testStringIsNotCompatibleWithToBeInt() {
        assertFalse(isCompatible("toBeInt", PhpType.STRING, project))
    }

    fun testBoolIsCompatibleWithToBeBool() {
        assertTrue(isCompatible("toBeBool", PhpType.BOOLEAN, project))
    }

    fun testTrueIsCompatibleWithToBeBool() {
        assertTrue(isCompatible("toBeBool", PhpType.TRUE, project))
    }

    fun testNullIsCompatibleWithToBeNull() {
        assertTrue(isCompatible("toBeNull", PhpType.NULL, project))
    }

    fun testArrayIsCompatibleWithToBeArray() {
        assertTrue(isCompatible("toBeArray", PhpType.ARRAY, project))
    }

    fun testTypedArrayIsCompatibleWithToBeArray() {
        assertTrue(isCompatible("toBeArray", PhpType().add(PhpType.pluralise("\\App\\Models\\Employee", 1)), project))
    }

    // --- isCompatible: union types ---

    fun testNullableStringIsCompatibleWithToBeString() {
        val type = PhpType().add(PhpType._STRING).add(PhpType._NULL)
        assertTrue(isCompatible("toBeString", type, project))
    }

    fun testNullableStringIsCompatibleWithToBeNull() {
        val type = PhpType().add(PhpType._STRING).add(PhpType._NULL)
        assertTrue(isCompatible("toBeNull", type, project))
    }

    // --- isCompatible: always valid ---

    fun testToBeEmptyIsAlwaysValid() {
        assertTrue(isCompatible("toBeEmpty", PhpType.INT, project))
        assertTrue(isCompatible("toBeEmpty", PhpType.STRING, project))
    }

    // --- isCompatible: mixed ---

    fun testMixedIsAlwaysCompatible() {
        assertTrue(isCompatible("toBeString", PhpType.MIXED, project))
    }

    // --- isCompatible: unknown method ---

    fun testUnknownMethodIsAlwaysCompatible() {
        assertTrue(isCompatible("unknownMethod", PhpType.INT, project))
    }

    // --- isCompatible: objects ---

    fun testObjectIsCompatibleWithToBeObject() {
        assertTrue(isCompatible("toBeObject", PhpType().add("\\App\\Models\\Employee"), project))
    }

    fun testStringIsNotCompatibleWithToBeObject() {
        assertFalse(isCompatible("toBeObject", PhpType.STRING, project))
    }

    // --- isCompatible: narrowsTo ---

    fun testToBeStringNarrowsToString() {
        val rule = PestAssertionCompatibility.getRule("toBeString")
        assertNotNull(rule?.narrowsTo)
        assertEquals(setOf(PhpType._STRING), rule!!.narrowsTo)
    }

    fun testToBeInstanceOfHasNoNarrowsTo() {
        val rule = PestAssertionCompatibility.getRule("toBeInstanceOf")
        assertNull(rule?.narrowsTo)
    }

    // --- formatTypeName ---

    fun testFormatTypeNameWithSimpleType() {
        val formatted = PestAssertionCompatibility.formatTypeName(PhpType.STRING)
        assertEquals("string", formatted)
    }
}
