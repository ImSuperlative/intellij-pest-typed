package com.github.imsuperlative.intellijpesttyped

import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.fixtures.BasePlatformTestCase

@TestDataPath($$"$CONTENT_ROOT/src/test/testData")
abstract class PestLightCodeFixture : BasePlatformTestCase() {

    override fun getBasePath() = "src/test/testData"

    override fun setUp() {
        super.setUp()
        myFixture.copyFileToProject("stubs/pest.php", "pest.php")
    }

    override fun getTestDataPath() = basePath
}
