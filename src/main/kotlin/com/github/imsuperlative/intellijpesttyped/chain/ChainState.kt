package com.github.imsuperlative.intellijpesttyped.chain

import com.jetbrains.php.lang.psi.resolve.types.PhpType

data class ChainState(
    val tOriginal: PhpType?,
    val tValue: PhpType,
    val isExpectation: Boolean = false,
    val hasPassedAssertion: Boolean = false,
    val isNegated: Boolean = false,
) {
    /**
     * The type to resolve properties/methods from on the underlying value.
     * On Expectation: always tValue (the wrapped type).
     * On HOE after assertion: backtracks to tOriginal (the object we're chaining on).
     */
    val typeForPropertyResolution: PhpType
        get() =
            if (isExpectation) {
                tValue
            } else if (hasPassedAssertion) {
                tOriginal ?: tValue
            } else {
                tValue
            }

    /**
     * The type to expose as TValue for the current chain position.
     * On Expectation: always the current tValue.
     * On HOE after assertion: backtracks to tOriginal (the object we're chaining on).
     */
    val effectiveTValue: PhpType
        get() =
            if (isExpectation) {
                tValue
            } else if (hasPassedAssertion && tOriginal != null) {
                tOriginal
            } else {
                tValue
            }

    fun afterAssertion(): ChainState =
        if (isExpectation) {
            copy(isNegated = false)
        } else {
            copy(hasPassedAssertion = true, isNegated = false)
        }
}
