package com.github.imsuperlative.intellijpesttyped

import com.intellij.testFramework.TestDataPath
import com.intellij.util.indexing.FileBasedIndex
import com.jetbrains.php.lang.PhpFileType

@TestDataPath($$"$CONTENT_ROOT/src/test/testData")
class CustomExpectationIndexTest : PestLightCodeFixture() {

    fun testIndexesSimpleExtend() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            expect()->extend('toBeCollection', function () {
                return $this->toBeInstanceOf(\Illuminate\Support\Collection::class);
            });
        """.trimIndent())

        val names = CustomExpectationIndex.getAllNames(project)
        assertTrue("Should index 'toBeCollection'", "toBeCollection" in names)
    }

    fun testIndexesMultipleExtends() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            expect()->extend('toBeEvent', function () {
                return $this->toBeInstanceOf(\App\Models\Event::class);
            });
            expect()->extend('toBeUser', function () {
                return $this->toBeInstanceOf(\App\Models\User::class);
            });
        """.trimIndent())

        val names = CustomExpectationIndex.getAllNames(project)
        assertTrue("Should index 'toBeEvent'", "toBeEvent" in names)
        assertTrue("Should index 'toBeUser'", "toBeUser" in names)
    }

    fun testPestTypeAnnotationNarrows() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            /** @pest-type \App\Models\Event */
            expect()->extend('toBeEvent', function () {
                return $this->toBeInstanceOf(\App\Models\Event::class);
            });
        """.trimIndent())

        val fqn = CustomExpectationIndex.getNarrowingType("toBeEvent", project)
        assertNotNull("Should have narrowing type from @pest-type", fqn)
        assertEquals("\\App\\Models\\Event", fqn)
    }

    fun testPestTypeAnnotationWithoutLeadingBackslash() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            /** @pest-type App\Models\User */
            expect()->extend('toBeUser', function () {
                return $this->toBeInstanceOf(\App\Models\User::class);
            });
        """.trimIndent())

        val fqn = CustomExpectationIndex.getNarrowingType("toBeUser", project)
        assertNotNull("Should have narrowing type with added backslash", fqn)
        assertEquals("\\App\\Models\\User", fqn)
    }

    fun testNoAnnotationReturnsNull() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            expect()->extend('toBeActiveEvent', function () {
                return $this->toBeInstanceOf(\App\Models\Event::class)->is_active->toBeTrue();
            });
        """.trimIndent())

        val fqn = CustomExpectationIndex.getNarrowingType("toBeActiveEvent", project)
        assertNull("Should not have narrowing type without @pest-type", fqn)
    }

    fun testAnnotationDoesNotSpillToNextExtend() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            /** @pest-type \App\Models\Event */
            expect()->extend('toBeEvent', function () {
                return $this->toBeInstanceOf(\App\Models\Event::class);
            });
            expect()->extend('toBeModel', function () {
                return $this->toBeInstanceOf(\Illuminate\Database\Eloquent\Model::class);
            });
            /** @pest-type \Illuminate\Support\Collection */
            expect()->extend('toBeCollection2', function () {
                return $this->toBeInstanceOf(\Illuminate\Support\Collection::class);
            });
            expect()->extend('toBeActiveEvent', function () {
                return $this->toBeInstanceOf(\App\Models\Event::class);
            });
        """.trimIndent())

        assertEquals("\\App\\Models\\Event", CustomExpectationIndex.getNarrowingType("toBeEvent", project))
        assertNull("toBeModel should not inherit annotation", CustomExpectationIndex.getNarrowingType("toBeModel", project))
        assertEquals("\\Illuminate\\Support\\Collection", CustomExpectationIndex.getNarrowingType("toBeCollection2", project))
        assertNull("toBeActiveEvent should not inherit annotation", CustomExpectationIndex.getNarrowingType("toBeActiveEvent", project))
    }

    fun testNonExtendCallNotIndexed() {
        myFixture.configureByText(PhpFileType.INSTANCE, """
            <?php
            expect(42)->toBeInt();
        """.trimIndent())

        val names = CustomExpectationIndex.getAllNames(project)
        assertFalse("toBeInt should not be indexed as custom expectation", "toBeInt" in names)
    }

    fun testUnrelatedExtendNotIndexed() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Foo { public function extend(string $name, callable $fn) {} }
            (new Foo())->extend('something', function () {});
        """.trimIndent())

        val names = CustomExpectationIndex.getAllNames(project)
        assertFalse("Non-expect extend should not be indexed", "something" in names)
    }
}
