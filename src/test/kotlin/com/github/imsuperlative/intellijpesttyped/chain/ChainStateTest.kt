package com.github.imsuperlative.intellijpesttyped.chain

import com.jetbrains.php.lang.psi.resolve.types.PhpType
import junit.framework.TestCase

class ChainStateTest : TestCase() {
    private val stringType = PhpType.STRING
    private val intType = PhpType.INT

    // --- typeForPropertyResolution ---

    fun testTypeForPropertyResolutionOnExpectation() {
        val state = ChainState(tOriginal = null, tValue = stringType, isExpectation = true)
        assertEquals(stringType, state.typeForPropertyResolution)
    }

    fun testTypeForPropertyResolutionOnHOEBeforeAssertion() {
        val state = ChainState(tOriginal = stringType, tValue = intType, isExpectation = false)
        assertEquals(intType, state.typeForPropertyResolution)
    }

    fun testTypeForPropertyResolutionOnHOEAfterAssertion() {
        val state =
            ChainState(
                tOriginal = stringType,
                tValue = intType,
                isExpectation = false,
                hasPassedAssertion = true,
            )
        assertEquals(stringType, state.typeForPropertyResolution)
    }

    // --- effectiveTValue ---

    fun testEffectiveTValueOnExpectation() {
        val state = ChainState(tOriginal = null, tValue = stringType, isExpectation = true)
        assertEquals(stringType, state.effectiveTValue)
    }

    fun testEffectiveTValueOnHOEAfterAssertionBacktracks() {
        val state =
            ChainState(
                tOriginal = stringType,
                tValue = intType,
                isExpectation = false,
                hasPassedAssertion = true,
            )
        assertEquals(stringType, state.effectiveTValue)
    }

    fun testEffectiveTValueOnHOEBeforeAssertion() {
        val state = ChainState(tOriginal = stringType, tValue = intType, isExpectation = false)
        assertEquals(intType, state.effectiveTValue)
    }

    // --- afterAssertion ---

    fun testAfterAssertionOnExpectationResetsNegation() {
        val state =
            ChainState(
                tOriginal = null,
                tValue = stringType,
                isExpectation = true,
                isNegated = true,
            )
        val after = state.afterAssertion()
        assertTrue(after.isExpectation)
        assertFalse(after.isNegated)
        assertFalse(after.hasPassedAssertion)
    }

    fun testAfterAssertionOnHOESetsPassedFlag() {
        val state =
            ChainState(
                tOriginal = stringType,
                tValue = intType,
                isExpectation = false,
                isNegated = true,
            )
        val after = state.afterAssertion()
        assertTrue(after.hasPassedAssertion)
        assertFalse(after.isNegated)
    }
}
