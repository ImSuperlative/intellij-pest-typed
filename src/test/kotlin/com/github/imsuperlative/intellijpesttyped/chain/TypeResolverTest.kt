package com.github.imsuperlative.intellijpesttyped.chain

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.testFramework.TestDataPath
import com.jetbrains.php.lang.psi.resolve.types.PhpType

@TestDataPath($$"$CONTENT_ROOT/testData/")
class TypeResolverTest : PestPluginTestCase() {
    // --- extractIterableValueType ---

    fun testExtractFromArraySyntax() {
        val type = PhpType().add(PhpType.pluralise("\\App\\Models\\Employee", 1))
        val result = extractIterableValueType(type, project)
        assertNotNull(result)
        assertTrue(result!!.typesWithParametrisedParts.any { it.contains("Employee") })
    }

    fun testExtractFromGenericSyntax() {
        val type = PhpType.createParametrized("\\Illuminate\\Support\\Collection", "\\int", "\\App\\Models\\Employee")
        val result = extractIterableValueType(type, project)
        assertNotNull(result)
        assertTrue(result!!.typesWithParametrisedParts.any { it.contains("Employee") })
    }

    fun testExtractReturnsNullForNonIterable() {
        val type = PhpType().add(PhpType._STRING)
        assertNull(extractIterableValueType(type, project))
    }

    // --- narrowTypeByPrimitives ---

    fun testNarrowUnionToString() {
        val union = PhpType().add(PhpType._STRING).add(PhpType._INT).add(PhpType._NULL)
        val result = narrowTypeByPrimitives(union, setOf(PhpType._STRING))
        assertEquals(setOf("\\string"), result.typesWithParametrisedParts)
    }

    fun testNarrowFallsBackToTargetWhenNoMatch() {
        val type = PhpType().add(PhpType._INT)
        val result = narrowTypeByPrimitives(type, setOf(PhpType._STRING))
        assertEquals(setOf("\\string"), result.typesWithParametrisedParts)
    }

    // --- narrowTypeByInheritance ---

    fun testNarrowByInheritanceKeepsMatchingClass() {
        val union = PhpType().add("\\App\\Models\\Employee").add(PhpType._NULL)
        val result = narrowTypeByInheritance(union, "\\App\\Models\\Employee", project)
        assertTrue(result.typesWithParametrisedParts.any { it.contains("Employee") })
        assertFalse(result.typesWithParametrisedParts.any { it == PhpType._NULL })
    }

    fun testNarrowByInheritanceFallsBackToTarget() {
        val type = PhpType().add(PhpType._STRING)
        val result = narrowTypeByInheritance(type, "\\App\\Models\\Employee", project)
        assertTrue(result.typesWithParametrisedParts.any { it.contains("Employee") })
    }

    // --- resolvePropertyType ---

    fun testResolvePropertyTypeFindsField() {
        val type = PhpType().add("\\App\\Models\\Employee")
        val result = resolvePropertyType(type, "email", project)
        assertNotNull("Should resolve 'email' property on Employee", result)
    }

    fun testResolvePropertyTypeReturnsNullForMissing() {
        val type = PhpType().add("\\App\\Models\\Employee")
        assertNull(resolvePropertyType(type, "nonExistentProp", project))
    }

    // --- resolveMethodReturnType ---

    fun testResolveMethodReturnType() {
        val type = PhpType().add("\\App\\Models\\Employee")
        val result = resolveMethodReturnType(type, "team", project)
        assertNotNull("Should resolve 'team' method return type", result)
    }

    fun testResolveMethodReturnTypeReturnsNullForMissing() {
        val type = PhpType().add("\\App\\Models\\Employee")
        assertNull(resolveMethodReturnType(type, "nonExistentMethod", project))
    }
}
