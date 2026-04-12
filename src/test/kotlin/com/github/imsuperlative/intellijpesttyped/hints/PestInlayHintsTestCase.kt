package com.github.imsuperlative.intellijpesttyped.hints

import com.github.imsuperlative.intellijpesttyped.PestProjectDescriptor
import com.intellij.testFramework.LightProjectDescriptor
import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.utils.inlays.declarative.DeclarativeInlayHintsProviderTestCase

@TestDataPath($$"$CONTENT_ROOT/testData")
abstract class PestInlayHintsTestCase : DeclarativeInlayHintsProviderTestCase() {
    override fun getTestDataPath(): String = "src/test/testData"

    override fun getProjectDescriptor(): LightProjectDescriptor = PestProjectDescriptor.FULL
}
