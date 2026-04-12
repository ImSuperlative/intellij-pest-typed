package com.github.imsuperlative.intellijpesttyped.common

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.TestDataPath
import com.jetbrains.php.lang.psi.elements.impl.MethodReferenceImpl

@TestDataPath($$"$CONTENT_ROOT/testData/")
class ExpectExtendParserTest : PestPluginTestCase() {
    private fun methodRef(): MethodReferenceImpl {
        val ref = PsiTreeUtil.findChildOfType(myFixture.file, MethodReferenceImpl::class.java)
        assertNotNull("Should find MethodReference in file", ref)
        return ref!!
    }

    fun testIsExpectExtendCall() {
        configureByPhpCode("expect()->extend('toBeAdmin', function () {});")
        assertTrue(isExpectExtendCall(methodRef()))
    }

    fun testIsNotExpectExtendForOtherReceiver() {
        configureByPhpCode("something()->extend('notExpect', function () {});")
        assertFalse(isExpectExtendCall(methodRef()))
    }

    fun testIsNotExpectExtendForOtherMethod() {
        configureByPhpCode("expect()->toBe('notExtend');")
        assertFalse(isExpectExtendCall(methodRef()))
    }

    fun testExtractExtendName() {
        configureByPhpCode("expect()->extend('toBeAdmin', function () {});")
        assertEquals("toBeAdmin", extractExtendName(methodRef()))
    }

    fun testExtractNarrowingAnnotation() {
        configureByPhpCode(
            """
            /** @pest-type \App\Models\User */
            expect()->extend('toBeAdmin', function () {});
            """.trimIndent(),
        )
        assertEquals("\\App\\Models\\User", extractNarrowingAnnotation(methodRef()))
    }

    fun testExtractNarrowingAnnotationReturnsNullWithoutTag() {
        configureByPhpCode("expect()->extend('toBeAdmin', function () {});")
        assertNull(extractNarrowingAnnotation(methodRef()))
    }
}
