package com.github.imsuperlative.intellijpesttyped.common

import com.jetbrains.php.lang.psi.resolve.types.PhpType
import junit.framework.TestCase

class PhpTypeExtTest : TestCase() {
    fun testResolvedTypesFiltersSigned() {
        val type = PhpType().add(PhpType._STRING).add("#M#C\\Foo.bar")
        val resolved = type.resolvedTypes()
        assertTrue("\\string" in resolved)
        assertFalse(resolved.any { it.startsWith("#") })
    }

    fun testResolvedTypesIncludesParametrised() {
        val type = PhpType.createParametrized("\\Pest\\Expectation", "\\string")
        val resolved = type.resolvedTypes()
        assertTrue(resolved.any { it.contains("Expectation<\\string>") })
    }

    fun testCleanTypesFiltersMixed() {
        val type = PhpType().add(PhpType._STRING).add(PhpType._MIXED)
        val clean = type.cleanTypes()
        assertTrue("\\string" in clean)
        assertFalse(clean.any { it == PhpType._MIXED })
    }

    fun testCleanTypesOnPureType() {
        val clean = PhpType.INT.cleanTypes()
        assertEquals(setOf("\\int"), clean)
    }
}
