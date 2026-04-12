package com.github.imsuperlative.intellijpesttyped.providers

import com.github.imsuperlative.intellijpesttyped.PestPluginTestCase
import com.intellij.testFramework.TestDataPath

@TestDataPath($$"$CONTENT_ROOT/testData/")
@Suppress("LargeClass")
class PestExpectationTypeProviderTest : PestPluginTestCase() {
    private val typeProvider = PestExpectationTypeProvider()

    // --- expect() call ---

    fun testExpectCallReturnsParametrized() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectCallReturnsParametrized.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Employee>")
    }

    fun testExpectCallWithPropertyArg() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectCallWithPropertyArg.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Team>")
    }

    fun testExpectCallFiltersMixed() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectCallFiltersMixed.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Employee>")
    }

    // --- Property access (HigherOrderExpectation) ---

    fun testExpectPropertyAccess() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectPropertyAccess.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testChainAfterAssertion() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ChainAfterAssertion.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testDeepChainMultipleProperties() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/DeepChainMultipleProperties.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\null|\\string>")
    }

    fun testNonExpectChainReturnsNull() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NonExpectChainReturnsNull.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertNull("Non-expect chain should return null", type)
    }

    // --- Assertion methods ---

    fun testExpectAssertionReturnsExpectation() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectAssertionReturnsExpectation.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testNotChainPreservesType() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NotChainPreservesType.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testToBeInstanceOfNarrows() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ToBeInstanceOfNarrows.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- Utility methods ---

    fun testDdPreservesChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/DdPreservesChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testDumpPreservesChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/DumpPreservesChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- and() chain reset ---

    fun testAndResetsChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/AndResetsChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- Method on HOE ---

    fun testMethodCallOnHOEResolvesReturnType() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/MethodCallOnHOEResolvesReturnType.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\int<0,max>>")
    }

    // --- Closure parameters ---

    fun testScopedClosureParam() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ScopedClosureParam.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Team>")
    }

    fun testEachClosureParam() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/EachClosureParam.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testEachOnTypedArrayExtractsElement() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/EachOnTypedArrayExtractsElement.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Role>")
    }

    fun testSequenceClosureParam() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/SequenceClosureParam.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testScopedOnDirectExpect() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ScopedOnDirectExpect.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Employee|\\null>")
    }

    fun testScopedAfterAssertionChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ScopedAfterAssertionChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Team>")
    }

    fun testEachAfterAssertionChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/EachAfterAssertionChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    // --- not ---

    fun testDoubleNotTogglesBack() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/DoubleNotTogglesBack.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testNotOnPropertyChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NotOnPropertyChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testNotResetsAfterAssertion() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NotResetsAfterAssertion.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testChainAfterNotAndNonNarrowingAssertion() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ChainAfterNotAndNonNarrowingAssertion.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- and() ---

    fun testMultipleAndChains() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/MultipleAndChains.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- toBeInstanceOf ---

    fun testToBeInstanceOfThenPropertyAccess() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ToBeInstanceOfThenPropertyAccess.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    // --- each/sequence backtracking ---

    fun testEachBacktracksToOriginal() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/EachBacktracksToOriginal.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testSequenceBacktracksToOriginal() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/SequenceBacktracksToOriginal.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testSecondEachAfterFirstEach() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/SecondEachAfterFirstEach.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    // --- Scalars ---

    fun testExpectScalar() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectScalar.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\string>")
    }

    fun testExpectArray() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ExpectArray.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    // --- Real-world patterns ---

    fun testChainedAssertionsThenPropertyAccess() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ChainedAssertionsThenPropertyAccess.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testNotToBeNull() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NotToBeNull.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testNarrowThenValueAssertion() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/NarrowThenValueAssertion.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\App\\Models\\Employee|\\null>")
    }

    fun testToBeInstanceOfThenMultipleProperties() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/ToBeInstanceOfThenMultipleProperties.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\App\\Models\\Employee>")
    }

    fun testMethodCallOnValueBeforeExpect() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/MethodCallOnValueBeforeExpect.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\App\\Models\\Employee")
    }

    fun testPropertyAfterNotToBeNull() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/PropertyAfterNotToBeNull.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectations\\HigherOrderExpectation<\\string>")
    }

    fun testRepeatedPropertyAssertionChain() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/RepeatedPropertyAssertionChain.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation<\\int>")
    }

    fun testSequenceWithInlineClosures() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/SequenceWithInlineClosures.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }

    fun testAndThenSequenceWithClosure() {
        myFixture.configureByFile("providers/PestExpectationTypeProvider/AndThenSequenceWithClosure.php")
        val type = typeProvider.getType(typedElementAtCaret())
        assertTypeContains(type, "\\Pest\\Expectation")
    }
}
