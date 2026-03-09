package com.github.imsuperlative.intellijpesttyped

import com.intellij.testFramework.TestDataPath
import com.jetbrains.php.lang.PhpFileType
import com.jetbrains.php.lang.psi.elements.FieldReference
import com.jetbrains.php.lang.psi.elements.FunctionReference
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.Parameter
import com.intellij.psi.util.PsiTreeUtil

@TestDataPath($$"$CONTENT_ROOT/src/test/testData")
class PestExpectationTypeProviderTest : PestLightCodeFixture() {

    private val typeProvider = PestExpectationTypeProvider()

    // --- Chain building tests ---

    fun testExpectPropertyAccessBuildsChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull("Should build chain from expect()", chain)
        assertEquals(2, chain!!.size)
        assertTrue(chain[0] is ChainLink.Expect)
        assertEquals("name", (chain[1] as ChainLink.Property).name)
    }

    fun testChainWithAssertionMethod() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public string $email; }
            expect(new User())->name->toBeString()->ema<caret>il;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        assertEquals(4, chain!!.size)
    }

    fun testNotPropertyPreservesChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->not->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        assertEquals(3, chain!!.size)
        assertEquals("not", (chain[1] as ChainLink.Property).name)
    }

    fun testNonExpectChainReturnsNull() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Foo { public string $bar; }
            (new Foo())->ba<caret>r;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNull("Non-expect chain should return null", chain)
    }

    // --- Type resolution tests ---

    fun testPropertyAccessResolvesType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("Type provider should return a type", type)
        val typeStrings = type!!.types
        assertTrue("Should contain HigherOrderExpectation", typeStrings.any { it.contains("HigherOrderExpectation") })
    }

    fun testAssertionOnExpectReturnsExpectationType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull(type)
        val typeStrings = type!!.types
        assertTrue("Should contain Expectation", typeStrings.any { it.contains("Expectation") })
    }

    fun testChainAfterAssertionResolvesFromOriginal() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; }
            expect(new User())->name->toBeString()->ag<caret>e;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Chain should resolve successfully", state)
        assertFalse("Should be on HO, not Expectation", state!!.isExpectation)
        assertNotNull("tOriginal should be set", state.tOriginal)
    }

    // --- scoped() closure parameter tests ---

    fun testScopedClosureParameterInfersType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public Form $form; }
            class Form { public int $id; }
            expect(new User())->form->scoped(function ($fo<caret>rm) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("scoped() closure param should have inferred type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation FQN for scoped param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    fun testScopedOnDirectExpectInfersExpectationType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->scoped(function ($us<caret>er) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("scoped() on expect should infer closure param type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    // --- each() closure parameter tests ---

    fun testEachClosureParameterInfersType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public array $tags; }
            expect(new User())->tags->each(function ($ta<caret>g) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("each() closure param should have inferred type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for each param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    // --- sequence() closure parameter tests ---

    fun testSequenceClosureParameterInfersType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->sequence(function ($us<caret>er) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("sequence() closure param should have inferred type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for sequence param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    // --- each/sequence with typed arrays extract element type ---

    fun testEachOnTypedArrayExtractsElementType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Tag { public string $label; }
            class User {
                /** @var Tag[] */
                public array $tags;
            }
            expect(new User())->tags->each(function ($ta<caret>g) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("each() on Tag[] should infer closure param type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Tag in type for each() on Tag[], got: $typeStrings",
            typeStrings.any { it.contains("Tag") }
        )
    }

    fun testSequenceOnTypedArrayExtractsElementType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Field { public int $id; }
            class Schema {
                /** @var Field[] */
                public array $fields;
            }
            expect(new Schema())->fields->sequence(function ($fie<caret>ld) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("sequence() on Field[] should infer closure param type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Field in type for sequence() on Field[], got: $typeStrings",
            typeStrings.any { it.contains("Field") }
        )
    }

    // --- not + HOE chain tests ---

    fun testNotAfterPropertyAccessPreservesState() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->name->not->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull(state)
        // After ->name->not->toBeString(), isNegated should be false (reset after assertion)
        assertFalse("isNegated should be false after assertion", state!!.isNegated)
    }

    // --- Custom expectation tests ---

    fun testCustomExpectationPreservesChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect()->extend('toBeSpecial', function () {});
            expect(new User())->toBeSpecial()->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("Custom expectation should preserve chain", type)
        val typeStrings = type!!.types
        assertTrue("Should contain HigherOrderExpectation", typeStrings.any { it.contains("HigherOrderExpectation") })
    }

    fun testCustomExpectationWithPestTypeNarrows() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Model { public int $id; }
            class Event extends Model { public string $title; }
            /** @pest-type \Event */
            expect()->extend('toBeEvent', function () {});
            expect(new Model())->toBeEvent()->tit<caret>le;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Chain with @pest-type narrowing should resolve", state)
    }

    // --- and() chain reset tests ---

    fun testAndResetsChainToNewValue() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect([1, 2])->toBeArray()->and(new User())->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("->and() should reset chain to new value type", state)
        assertFalse("After ->and()->name, should be on HOE", state!!.isExpectation)
    }

    fun testAndResetsTypeForAssertionAfterAnd() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect([1, 2])->toBeArray()->and(new User())->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        // Resolve up to but not including toBeString — should be Expectation<User>, not array
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertTrue("After ->and(User), should be on Expectation", state!!.isExpectation)
        assertTrue(
            "tValue after ->and(new User()) should contain User, got: ${state.tValue}",
            state.tValue.types.any { it.contains("User") }
        )
    }

    fun testMultipleAndChains() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            class Order { public int $total; }
            expect('hello')->toBeString()->and(new User())->name->toBeString()->and(new Order())->tot<caret>al;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Multiple ->and() should resolve", state)
        assertFalse("Should be on HOE after property access", state!!.isExpectation)
    }

    fun testAndAfterPropertyAccessOnHOE() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            class Order { public int $total; }
            expect(new User())->name->toBeString()->and(new Order())->tot<caret>al;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("->and() after HOE chain should resolve", state)
    }

    fun testAndClearsOriginalType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; }
            class Order { public int $total; }
            expect(new User())->name->toBeString()->and(new Order())->total->toBe<caret>Int();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        // Resolve the full chain: after ->and(Order)->total, tOriginal should be Order, not User
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertNotNull("tOriginal should be set from ->and(Order) chain", state!!.tOriginal)
        assertTrue(
            "tOriginal should be Order (not User), got: ${state.tOriginal}",
            state.tOriginal!!.types.any { it.contains("Order") }
        )
    }

    // --- Chained assertion on same property (false positive regression) ---

    fun testChainedAssertionsOnPropertyUsesNarrowedType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class FormFieldData {
                public bool $is_attending;
                public bool $is_trigger;
                public string $type;
            }
            expect(new FormFieldData())->type->toBe('test')->is_attending->toBeBool()->toBe<caret>True();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        // Resolve up to toBeTrue — tValue should be bool (from toBeBool narrowing), NOT FormFieldData
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertTrue(
            "tValue before toBeTrue should be bool (not original class), got: ${state!!.tValue}",
            state.tValue.types.any { it == "\\bool" || it == "bool" }
        )
        assertFalse("Should not be on Expectation", state.isExpectation)
    }

    fun testTripleChainedAssertionsOnProperty() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public int $age; }
            expect(new User())->age->toBeInt()->toBeGreater<caret>Than(0);
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertTrue(
            "tValue should be int after toBeInt narrowing, got: ${state!!.tValue}",
            state.tValue.types.any { it == "\\int" || it == "int" }
        )
    }

    // --- Assertion narrowing tests ---

    fun testToBeStringNarrowsType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull(state)
        assertTrue(
            "After toBeString(), tValue should contain string, got: ${state!!.tValue}",
            state.tValue.types.any { it == "\\string" || it == "string" }
        )
    }

    fun testToBeInstanceOfNarrowsType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Model { public int $id; }
            class Event extends Model { public string $title; }
            expect(new Model())->toBeInstanceOf(Event::class)->tit<caret>le;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("toBeInstanceOf should narrow and allow accessing Event properties", state)
    }

    fun testNarrowingPreservesChainAfterAssertion() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; }
            expect(new User())->name->toBeString()->ag<caret>e;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("After assertion, should still resolve further properties from original", state)
        assertFalse(state!!.isExpectation)
    }

    // --- Deep chain tests ---

    fun testDeepChainMultipleAssertionsAndProperties() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; public Form $form; }
            class Form { public int $id; public string $title; }
            expect(new User())->name->toBeString()->age->toBeInt()->form->tit<caret>le;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Deep chain with multiple assertions and properties should resolve", state)
    }

    fun testDeepChainResolvesBackToOriginalAfterEachAssertion() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; public array $tags; }
            expect(new User())->name->toBeString()->age->toBeInt()->tags->toBeA<caret>rray();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        // Resolve up to toBeArray to check the state
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull("Should resolve through deep chain", state)
    }

    // --- not toggle tests ---

    fun testDoubleNotTogglesBack() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->not->not->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertFalse("not->not should toggle back to false", state!!.isNegated)
    }

    fun testNotOnHOEChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->name->not->toBe<caret>Int();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertTrue("not should be set before assertion", state!!.isNegated)
    }

    // --- Utility chain method tests ---

    fun testDdPreservesChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->dd()->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("dd() should preserve chain", type)
        val typeStrings = type!!.types
        assertTrue("Should contain HigherOrderExpectation", typeStrings.any { it.contains("HigherOrderExpectation") })
    }

    fun testDumpPreservesChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->dump()->na<caret>me;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("dump() should preserve chain", type)
        val typeStrings = type!!.types
        assertTrue("Should contain HigherOrderExpectation", typeStrings.any { it.contains("HigherOrderExpectation") })
    }

    // --- Method call on HOE proxy tests ---

    fun testMethodCallOnHOEResolvesReturnType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Collection {
                /** @return int */
                public function count(): int { return 0; }
            }
            class User { public Collection $items; }
            expect(new User())->items->count()->toBe<caret>Int();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull("Method call on HOE should resolve return type", state)
    }

    // --- scoped/each/sequence after assertion chains ---

    fun testScopedAfterAssertionChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public Form $form; public string $name; }
            class Form { public int $id; }
            expect(new User())->name->toBeString()->form->scoped(function ($fo<caret>rm) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("scoped() after assertion chain should infer closure param", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for scoped param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    fun testEachAfterAssertionChain() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public array $tags; public string $name; }
            expect(new User())->name->toBeString()->tags->each(function ($ta<caret>g) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("each() after assertion chain should infer closure param", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for each param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    // --- Edge cases ---

    fun testMethodCallOnExpectationProxiesToValue() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class FormFieldData {
                public bool $is_trigger;
                public function isActive(array $data): bool { return true; }
            }
            expect(new FormFieldData())->toBeInstanceOf(FormFieldData::class)
                ->isActive(['trigger' => 'yes'])->toBe<caret>Bool();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        // isActive() returns bool, so tValue should be bool (proxied through __call)
        assertTrue(
            "tValue after ->isActive() should be bool (proxied), got: ${state!!.tValue}",
            state.tValue.types.any { it == "\\bool" || it == "bool" }
        )
        assertFalse("After proxy method call, should be on HOE", state.isExpectation)
    }

    fun testMethodCallOnExpectationThenAssertion() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class FormFieldData {
                public function isActive(array $data): bool { return true; }
            }
            expect(new FormFieldData())->toBeInstanceOf(FormFieldData::class)
                ->isActive(['trigger' => 'yes'])->toBeBool()->toBe<caret>True();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertTrue(
            "tValue should be bool after isActive->toBeBool, got: ${state!!.tValue}",
            state.tValue.types.any { it == "\\bool" || it == "bool" }
        )
    }

    fun testTypedArrayIsCompatibleWithArrayAssertions() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Tag { public string $label; }
            class User {
                /** @var Tag[] */
                public array $tags;
            }
            expect(new User())->tags->toBeA<caret>rray();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull("Typed array property should resolve for assertion", state)
    }

    fun testExpectWithScalarValue() {
        myFixture.configureByText(PhpFileType.INSTANCE, """
            <?php
            expect('hello')->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Scalar expect should resolve", state)
        assertTrue("Should be on Expectation", state!!.isExpectation)
    }

    fun testExpectWithArrayValue() {
        myFixture.configureByText(PhpFileType.INSTANCE, """
            <?php
            expect([1, 2, 3])->toBeA<caret>rray();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Array expect should resolve", state)
    }

    fun testChainAfterNotAndNonNarrowingAssertion() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; public int $age; }
            expect(new User())->not->toBeEmpty()->ag<caret>e;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Chain after not->non-narrowing assertion should continue", state)
    }

    fun testNotResetsAfterAssertion() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expect(new User())->not->toBeEmpty()->toBe<caret>String();
        """.trimIndent())

        val ref = findMethodReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChainUpTo(chain!!, chain.size - 1, project)
        assertNotNull(state)
        assertFalse("isNegated should reset after assertion", state!!.isNegated)
    }

    // --- each/sequence chain continuation tests ---

    fun testEachBacktracksToOriginalForNextProperty() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Item { public string $label; }
            class Order {
                /** @var Item[] */
                public array $items;
                public string $status;
            }
            expect(new Order())->items->each(function ($item) {})->stat<caret>us;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Property after ->each() should resolve from original object", state)
    }

    fun testSequenceBacktracksToOriginalForNextProperty() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Item { public string $label; }
            class Order {
                /** @var Item[] */
                public array $items;
                public string $status;
            }
            expect(new Order())->items->sequence(function ($item) {})->stat<caret>us;
        """.trimIndent())

        val ref = findFieldReferenceAtCaret()
        val chain = buildChain(ref)
        assertNotNull(chain)
        val state = resolveChain(chain!!, project)
        assertNotNull("Property after ->sequence() should resolve from original object", state)
    }

    fun testSecondEachAfterFirstEachResolvesClosureParam() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Item { public string $label; }
            class Order {
                /** @var Item[] */
                public array $items;
                /** @var Item[] */
                public array $extras;
            }
            expect(new Order())
                ->items->each(function ($item) {})
                ->extras->each(function ($ite<caret>m) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("Second each() closure param should have inferred type", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for second each param, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    fun testEachAfterSequenceResolvesClosureParam() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Item { public string $label; }
            class Order {
                /** @var Item[] */
                public array $items;
                /** @var Item[] */
                public array $extras;
            }
            expect(new Order())
                ->items->sequence(function ($item) {})
                ->extras->each(function ($ite<caret>m) {});
        """.trimIndent())

        val param = findParameterAtCaret()
        val type = typeProvider.getType(param)
        assertNotNull("each() after sequence() should infer closure param", type)
        val typeStrings = type!!.types
        assertTrue(
            "Should contain Expectation for each param after sequence, got: $typeStrings",
            typeStrings.any { it.contains("Expectation") }
        )
    }

    // --- expect() FunctionReference interception tests ---

    fun testExpectCallReturnsParametrizedExpectationType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            expe<caret>ct(new User());
        """.trimIndent())

        val ref = findFunctionReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("expect() call should return a type", type)
        val parametrized = type!!.typesWithParametrisedParts
        assertTrue(
            "Should contain parametrized Expectation<User>, got: $parametrized",
            parametrized.any { it.contains("Expectation") && it.contains("User") }
        )
    }

    fun testExpectCallWithPropertyAccessArg() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class Address { public string $city; }
            class User { public Address $address; }
            expe<caret>ct((new User())->address);
        """.trimIndent())

        val ref = findFunctionReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("expect() with property arg should return a type", type)
        val parametrized = type!!.typesWithParametrisedParts
        assertTrue(
            "Should contain parametrized Expectation<Address>, got: $parametrized",
            parametrized.any { it.contains("Expectation") && it.contains("Address") }
        )
    }

    fun testExpectCallFiltersMixedFromArgType() {
        myFixture.configureByText(PhpFileType.INSTANCE, $$"""
            <?php
            class User { public string $name; }
            /** @return mixed|User */
            function getUser() {}
            expe<caret>ct(getUser());
        """.trimIndent())

        val ref = findFunctionReferenceAtCaret()
        val type = typeProvider.getType(ref)
        assertNotNull("expect() should filter mixed from arg type", type)
        val parametrized = type!!.typesWithParametrisedParts
        assertTrue(
            "Should contain User in parametrized type, got: $parametrized",
            parametrized.any { it.contains("User") }
        )
        assertFalse(
            "Should NOT contain mixed as standalone type, got: $parametrized",
            parametrized.any { it == "\\mixed" || it == "mixed" }
        )
    }

    // --- Helpers ---

    private fun findFieldReferenceAtCaret(): FieldReference {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val ref = PsiTreeUtil.getParentOfType(element, FieldReference::class.java)
        assertNotNull("Should find FieldReference at caret", ref)
        return ref!!
    }

    private fun findMethodReferenceAtCaret(): MethodReference {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val ref = PsiTreeUtil.getParentOfType(element, MethodReference::class.java)
        assertNotNull("Should find MethodReference at caret", ref)
        return ref!!
    }

    private fun findFunctionReferenceAtCaret(): FunctionReference {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val ref = PsiTreeUtil.getParentOfType(element, FunctionReference::class.java)
        assertNotNull("Should find FunctionReference at caret", ref)
        return ref!!
    }

    private fun findParameterAtCaret(): Parameter {
        val element = myFixture.file.findElementAt(myFixture.caretOffset - 1)
        val ref = PsiTreeUtil.getParentOfType(element, Parameter::class.java)
        assertNotNull("Should find Parameter at caret", ref)
        return ref!!
    }
}
