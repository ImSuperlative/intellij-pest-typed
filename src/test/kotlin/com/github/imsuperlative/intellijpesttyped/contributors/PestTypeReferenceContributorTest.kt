package com.github.imsuperlative.intellijpesttyped.contributors

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.testFramework.TestDataPath

@TestDataPath($$"$CONTENT_ROOT/testData/")
class PestTypeReferenceContributorTest : PestPluginTestCase() {
    fun testResolvesClassFromTag() {
        myFixture.configureByFile("contributors/PestTypeReferenceContributorTest/ResolvesClassFromTag.php")
        val ref = myFixture.getReferenceAtCaretPositionWithAssertion()
        val resolved = ref.resolve()
        assertNotNull("Reference '${ref.canonicalText}' did not resolve (expected Order class)", resolved)
    }

    fun testNoReferenceOnFirstSegment() {
        myFixture.configureByFile("contributors/PestTypeReferenceContributorTest/NoReferenceOnFirstSegment.php")
        val ref = myFixture.file.findReferenceAt(myFixture.caretOffset)
        assertNull("First segment (after backslash) should not have a pest-type reference", ref)
    }

    fun testNoReferenceOnNonPestTag() {
        myFixture.configureByFile("contributors/PestTypeReferenceContributorTest/NoReferenceOnNonPestTag.php")
        val ref = myFixture.file.findReferenceAt(myFixture.caretOffset)
        if (ref != null) {
            assertFalse(
                "Reference on @param tag should not be from our contributor",
                ref.javaClass.name.contains("PestTypeClassReference"),
            )
        }
    }
}
