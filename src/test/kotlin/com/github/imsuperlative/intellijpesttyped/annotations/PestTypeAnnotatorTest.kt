package com.github.imsuperlative.intellijpesttyped.annotations

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.testFramework.TestDataPath
import com.jetbrains.php.lang.highlighter.PhpHighlightingData

@TestDataPath($$"$CONTENT_ROOT/testData/")
class PestTypeAnnotatorTest : PestPluginTestCase() {
    fun testHighlightsExistingClass() {
        myFixture.configureByFile("annotations/PestTypeAnnotatorTest/HighlightsExistingClass.php")
        val highlights = myFixture.doHighlighting(HighlightSeverity.INFORMATION)

        val classHighlight =
            highlights.find {
                it.text == "\\App\\Models\\Employee" &&
                    it.forcedTextAttributesKey == PhpHighlightingData.CLASS
            }
        assertNotNull("@pest-type value should be highlighted as class reference", classHighlight)
    }

    fun testNoHighlightForNonExistentClass() {
        myFixture.configureByFile("annotations/PestTypeAnnotatorTest/NoHighlightForNonExistentClass.php")
        val highlights = myFixture.doHighlighting(HighlightSeverity.INFORMATION)

        val classHighlight =
            highlights.find {
                it.text == "\\App\\Models\\NonExistentClass" &&
                    it.forcedTextAttributesKey == PhpHighlightingData.CLASS
            }
        assertNull("Non-existent class should not be highlighted", classHighlight)
    }

    fun testNoHighlightForNonPestTag() {
        myFixture.configureByFile("annotations/PestTypeAnnotatorTest/NoHighlightForNonPestTag.php")
        val highlights = myFixture.doHighlighting(HighlightSeverity.INFORMATION)

        val pestHighlight =
            highlights.find {
                it.forcedTextAttributesKey == PhpHighlightingData.CLASS &&
                    it.text == "\\App\\Models\\Employee"
            }
        // PHPStorm may add its own @param highlights, so check specifically
        // that our annotator didn't fire (it only fires on @pest-type tags)
        assertNull("@param tag should not get pest-type highlighting", pestHighlight)
    }

    fun testNoHighlightWithoutValue() {
        myFixture.configureByFile("annotations/PestTypeAnnotatorTest/NoHighlightWithoutValue.php")
        val highlights = myFixture.doHighlighting(HighlightSeverity.INFORMATION)

        val pestHighlight =
            highlights.find {
                it.forcedTextAttributesKey == PhpHighlightingData.CLASS
            }
        assertNull("Empty @pest-type should not produce highlighting", pestHighlight)
    }
}
