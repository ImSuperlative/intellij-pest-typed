package com.github.imsuperlative.intellijpesttyped.hints

import com.intellij.testFramework.TestDataPath

private val provider = PestClosureParamInlayHintsProvider()

@TestDataPath($$"$CONTENT_ROOT/testData/")
class PestClosureParamInlayHintsProviderTest : PestInlayHintsTestCase() {
    fun testScopedClosureParam() {
        doTestProvider(
            "test.php",
            $$"""
            <?php
            use App\Models\Employee;
            expect(Employee::first())->team->scoped(function ($team/*<# : App\Models\Team #>*/) {});
            """.trimIndent(),
            provider,
        )
    }
}
