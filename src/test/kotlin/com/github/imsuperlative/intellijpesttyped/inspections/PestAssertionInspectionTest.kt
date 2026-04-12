package com.github.imsuperlative.intellijpesttyped.inspections

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.testFramework.TestDataPath

@TestDataPath($$"$CONTENT_ROOT/testData/")
class PestAssertionInspectionTest : PestPluginTestCase() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(PestAssertionInspection())
    }

    fun testImpossibleAssertions() {
        myFixture.testHighlighting(
            true,
            false,
            true,
            "inspections/PestAssertionInspectionTest/ImpossibleAssertions.php",
        )
    }
}
