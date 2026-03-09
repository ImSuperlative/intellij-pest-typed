package com.github.imsuperlative.intellijpesttyped

import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class PestAssertionInspectionTest : PestLightCodeFixture() {

    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(PestAssertionInspection())
    }

    fun testImpossibleAssertions() {
        myFixture.testHighlighting(
            true, false, true,
            "inspection/impossibleAssertions.php"
        )
    }
}
