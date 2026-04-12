package com.github.imsuperlative.intellijpesttyped

import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.IndexingTestUtil
import com.intellij.testFramework.LightProjectDescriptor
import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.jetbrains.php.lang.PhpFileType
import com.jetbrains.php.lang.psi.elements.PhpTypedElement
import com.jetbrains.php.lang.psi.resolve.types.PhpType

/**
 * Base test case for all Pest Typed plugin tests.
 *
 * Subclasses override [getProjectDescriptor] to select a shared
 * [PestProjectDescriptor] tier. Descriptors register stubs as
 * libraries (indexed once, stable across test methods) rather than
 * project files (re-indexed on every VFS change).
 */
@TestDataPath($$"$CONTENT_ROOT/testData")
abstract class PestPluginTestCase : BasePlatformTestCase() {
    override fun getTestDataPath(): String = "src/test/testData"

    override fun getProjectDescriptor(): LightProjectDescriptor = PestProjectDescriptor.FULL

    /**
     * Returns a fixture path derived from the current test method name.
     * Strips the "test" prefix and lowercases the first char.
     * e.g. `testExpectEloquentCount` → `expectEloquentCount.php`
     */
    protected fun fixture(): String {
        val packageSuffix =
            this::class.java.packageName
                .removePrefix("com.github.imsuperlative.intellijpesttyped")
                .trimStart('.')
                .replace('.', '/')
        val prefix = if (packageSuffix.isNotEmpty()) "$packageSuffix/" else ""
        val methodName = name.removePrefix("test").replaceFirstChar { it.uppercaseChar() }
        return "$prefix${this::class.simpleName}/$methodName.php"
    }

    protected fun configureByPhpCode(code: String) {
        myFixture.configureByText(PhpFileType.INSTANCE, "<?php $code")
    }

    /**
     * Finds the nearest PSI element of the given type at the caret position.
     */
    protected inline fun <reified T : PsiElement> elementAtCaret(): T {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val result = PsiTreeUtil.getParentOfType(element, T::class.java)
        assertNotNull("Should find ${T::class.simpleName} at caret", result)
        return result!!
    }

    /**
     * Finds the nearest PhpTypedElement at the caret position.
     * Use when you don't care about the specific PSI type.
     */
    protected fun typedElementAtCaret(): PhpTypedElement {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val result = PsiTreeUtil.getParentOfType(element, PhpTypedElement::class.java)
        assertNotNull("Should find PhpTypedElement at caret", result)
        return result!!
    }

    /**
     * Assert that the type at caret contains the expected parametrized type string.
     * Logs actual types on failure.
     */
    protected fun assertTypeContains(
        type: PhpType?,
        vararg expected: String,
    ) {
        assertNotNull("Type should not be null", type)
        val actual = type!!.typesWithParametrisedParts
        for (exp in expected) {
            assertTrue(
                "Expected type containing '$exp', actual: $actual",
                actual.any { it.contains(exp) },
            )
        }
    }

    /**
     * Assert that the type at caret exactly matches the expected parametrized types.
     * Logs actual types on failure.
     */
    protected fun assertTypeEquals(
        type: PhpType?,
        vararg expected: String,
    ) {
        assertNotNull("Type should not be null", type)
        val actual = type!!.typesWithParametrisedParts
        val expectedSet = expected.toSet()
        assertEquals("Types do not match.\nActual: $actual", expectedSet, actual)
    }

    /**
     * Wait for background indexing to complete.
     * Call after loading fixtures and before any assertions
     * that depend on indexes (completion, inspections, type resolution).
     */
    @Suppress("unused")
    protected fun waitForIndexing() {
        IndexingTestUtil.waitUntilIndexesAreReady(project)
    }

    override fun tearDown() {
        try {
            // subclasses can override and add cleanup before this
        } finally {
            super.tearDown()
        }
    }
}
