package com.github.imsuperlative.intellijpesttyped.common

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.TestDataPath

@TestDataPath($$"$CONTENT_ROOT/testData/common/")
class ClassResolverTest : PestPluginTestCase() {
    fun testResolveFqnPassesThrough() {
        val ctx = phpContext()
        assertEquals("\\App\\Models\\Order", ClassResolver.resolve("\\App\\Models\\Order", ctx))
    }

    fun testResolveShortNameFromImport() {
        val ctx = phpContext("use App\\Models\\Order;")
        assertEquals("\\App\\Models\\Order", ClassResolver.resolve("Order", ctx))
    }

    fun testResolvePartialNameFromImport() {
        val ctx = phpContext("use App\\Models;")
        assertEquals("\\App\\Models\\Order", ClassResolver.resolve("Models\\Order", ctx))
    }

    fun testResolveShortNameFallsBackToGlobal() {
        val ctx = phpContext()
        assertEquals("\\Order", ClassResolver.resolve("Order", ctx))
    }

    fun testResolveInNamespaceContext() {
        val ctx = phpContext("namespace App\\Models;")
        assertEquals("\\App\\Models\\Invoice", ClassResolver.resolve("Invoice", ctx))
    }

    fun testResolvePrimitiveReturnsNull() {
        val ctx = phpContext()
        assertNull(ClassResolver.resolve("string", ctx))
        assertNull(ClassResolver.resolve("int", ctx))
        assertNull(ClassResolver.resolve("bool", ctx))
        assertNull(ClassResolver.resolve("array", ctx))
    }

    fun testResolveEmptyReturnsNull() {
        val ctx = phpContext()
        assertNull(ClassResolver.resolve("", ctx))
    }

    fun testResolveSignedTypeReturnsNull() {
        val ctx = phpContext()
        assertNull(ClassResolver.resolve("#M#C\\Foo.bar", ctx))
    }

    fun testIsClassName() {
        assertTrue(ClassResolver.isClassName("Order"))
        assertTrue(ClassResolver.isClassName("\\App\\Models\\Order"))
        assertTrue(ClassResolver.isClassName("Models\\Order"))
        assertFalse(ClassResolver.isClassName(""))
        assertFalse(ClassResolver.isClassName("string"))
        assertFalse(ClassResolver.isClassName("int"))
        assertFalse(ClassResolver.isClassName("#M#C\\Foo"))
    }

    private fun phpContext(preamble: String = ""): PsiElement {
        configureByPhpCode("$preamble\n")
        return PsiTreeUtil.getDeepestLast(myFixture.file)
    }
}
