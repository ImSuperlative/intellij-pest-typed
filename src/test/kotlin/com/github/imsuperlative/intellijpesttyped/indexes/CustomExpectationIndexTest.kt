package com.github.imsuperlative.intellijpesttyped.indexes

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.testFramework.IndexingTestUtil
import com.intellij.testFramework.TestDataPath
import com.intellij.util.indexing.FileBasedIndex

@TestDataPath($$"$CONTENT_ROOT/testData/")
class CustomExpectationIndexTest : PestPluginTestCase() {
    private val indexId = CustomExpectationIndex().name

    private fun indexedValues(key: String): List<String> {
        val scope = GlobalSearchScope.projectScope(project)
        return FileBasedIndex.getInstance().getValues(indexId, key, scope)
    }

    fun testIndexesExpectExtendCalls() {
        myFixture.copyFileToProject("indexes/CustomExpectationIndexTest/ExtendWithoutType.php")
        myFixture.copyFileToProject("indexes/CustomExpectationIndexTest/ExtendWithPestType.php")
        myFixture.copyFileToProject("indexes/CustomExpectationIndexTest/NotExpectExtend.php")
        myFixture.copyFileToProject("indexes/CustomExpectationIndexTest/ExpectWithoutExtend.php")
        IndexingTestUtil.waitUntilIndexesAreReady(project)

        val allKeys = FileBasedIndex.getInstance().getAllKeys(indexId, project)

        // expect()->extend('toBeAdmin') without @pest-type stores empty string
        assertTrue("toBeAdmin should be indexed", "toBeAdmin" in allKeys)
        assertEquals(listOf(""), indexedValues("toBeAdmin"))

        // expect()->extend('toBeEmployee') with @pest-type stores the FQN
        assertTrue("toBeEmployee should be indexed", "toBeEmployee" in allKeys)
        assertEquals(listOf("\\App\\Models\\Employee"), indexedValues("toBeEmployee"))

        // something()->extend() and expect()->toBe() should not be indexed
        assertFalse("shouldNotBeIndexed must not appear", "shouldNotBeIndexed" in allKeys)
    }

    fun testIndexesExtendNestedInsideAnotherMethodCall() {
        myFixture.copyFileToProject("indexes/CustomExpectationIndexTest/NestedExtend.php")
        IndexingTestUtil.waitUntilIndexesAreReady(project)

        val allKeys = FileBasedIndex.getInstance().getAllKeys(indexId, project)

        assertTrue("toBeNested should be indexed", "toBeNested" in allKeys)
        assertEquals(listOf(""), indexedValues("toBeNested"))
    }
}
