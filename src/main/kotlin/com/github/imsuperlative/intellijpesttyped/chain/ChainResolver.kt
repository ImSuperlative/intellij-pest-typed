package com.github.imsuperlative.intellijpesttyped.chain

import com.github.imsuperlative.intellijpesttyped.PestAssertionCompatibility
import com.github.imsuperlative.intellijpesttyped.common.ASSERTION_METHODS
import com.github.imsuperlative.intellijpesttyped.common.CLOSURE_PARAM_METHODS
import com.github.imsuperlative.intellijpesttyped.common.EXPECTATION_CHAIN_METHODS
import com.github.imsuperlative.intellijpesttyped.common.EXPECTATION_FQN
import com.github.imsuperlative.intellijpesttyped.common.HIGHER_ORDER_FQN
import com.github.imsuperlative.intellijpesttyped.common.cleanTypes
import com.github.imsuperlative.intellijpesttyped.common.isIteratingMethod
import com.github.imsuperlative.intellijpesttyped.indexes.getCustomExpectationNarrowingType
import com.intellij.openapi.project.Project
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.psi.elements.Function
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.PhpTypedElement
import com.jetbrains.php.lang.psi.resolve.types.PhpType

fun resolveChain(
    chain: List<ChainLink>,
    project: Project,
): ChainState? = resolveChainUpTo(chain, chain.size, project)

fun resolveChainUpTo(
    chain: List<ChainLink>,
    endIndex: Int,
    project: Project,
): ChainState? {
    if (chain.isEmpty()) return null
    val expectLink = chain[0] as? ChainLink.Expect ?: return null

    var state =
        ChainState(
            tOriginal = null,
            tValue = expectLink.argType,
            isExpectation = true,
        )

    for (i in 1 until endIndex) {
        state = processLink(chain[i], state, project) ?: return null
    }

    return state
}

/**
 * Given a closure inside a scoped/each/sequence call,
 * resolve the TValue type that the closure parameter should receive.
 */
fun resolveClosureValueType(closure: Function): PhpType? {
    val methodRef = PsiTreeUtil.getParentOfType(closure, MethodReference::class.java) ?: return null
    val methodName = methodRef.name ?: return null
    if (methodName !in CLOSURE_PARAM_METHODS) return null

    val outerChain = buildChain(methodRef) ?: return null
    if (outerChain.size < 2) return null

    val stateBeforeMethod = resolveChainUpTo(outerChain, outerChain.size - 1, methodRef.project) ?: return null

    return if (isIteratingMethod(methodName)) {
        extractIterableValueType(stateBeforeMethod.effectiveTValue, methodRef.project)
            ?: stateBeforeMethod.effectiveTValue
    } else {
        stateBeforeMethod.tValue
    }
}

fun processLink(
    link: ChainLink,
    state: ChainState,
    project: Project,
): ChainState? =
    when (link) {
        is ChainLink.Expect -> null
        is ChainLink.Property -> processProperty(link, state, project)
        is ChainLink.Method -> processMethod(link, state, project)
    }

private fun processProperty(
    link: ChainLink.Property,
    state: ChainState,
    project: Project,
): ChainState? {
    if (link.name == "not") {
        return state.copy(isNegated = !state.isNegated)
    }

    val propType = resolvePropertyType(state.typeForPropertyResolution, link.name, project) ?: return null

    return transitionToHigherOrder(state, propType)
}

private fun processMethod(
    link: ChainLink.Method,
    state: ChainState,
    project: Project,
): ChainState? =
    when {
        link.name == "toBeInstanceOf" -> processInstanceOfAssertion(link, state, project)
        link.name in ASSERTION_METHODS -> processNarrowingAssertion(link, state)
        link.name == "and" -> processAndReset(link, project)
        link.name == "scoped" -> processScopedMethod(state)
        isIteratingMethod(link.name) -> state.afterAssertion()
        link.name in EXPECTATION_CHAIN_METHODS -> state.copy(isNegated = false)
        else -> processValueMethodOrCustomAssertion(link, state, project)
    }

private fun processInstanceOfAssertion(
    link: ChainLink.Method,
    state: ChainState,
    project: Project,
): ChainState {
    val targetFqn = extractClassFqnFromArgument(link.element)
    if (targetFqn != null) {
        val narrowedType = narrowTypeByInheritance(state.tValue, targetFqn, project)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

private fun processNarrowingAssertion(
    link: ChainLink.Method,
    state: ChainState,
): ChainState {
    val rule = PestAssertionCompatibility.getRule(link.name)
    if (rule?.narrowsTo != null) {
        val narrowedType = narrowTypeByPrimitives(state.tValue, rule.narrowsTo)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

/** `->and(newValue)` starts a fresh `Expectation<typeof(newValue)>` */
private fun processAndReset(
    link: ChainLink.Method,
    project: Project,
): ChainState {
    val methodRef = link.element as? MethodReference
    val arg = methodRef?.parameters?.firstOrNull() as? PhpTypedElement
    val argType = arg?.type?.global(project) ?: PhpType.MIXED
    return ChainState(tOriginal = null, tValue = argType, isExpectation = true)
}

/** `->scoped()` re-wraps the original object type for the closure */
private fun processScopedMethod(state: ChainState): ChainState =
    ChainState(
        tOriginal = state.tOriginal,
        tValue = state.tOriginal ?: state.tValue,
        isExpectation = false,
    )

/**
 * For unknown methods on Expectation: first try proxying to the underlying value's method
 * (Pest proxies via __call to HigherOrderExpectation). If no such method exists, treat it
 * as a custom assertion registered via `expect()->extend()`.
 */
private fun processValueMethodOrCustomAssertion(
    link: ChainLink.Method,
    state: ChainState,
    project: Project,
): ChainState? {
    if (state.isExpectation) {
        val proxyReturnType = resolveMethodReturnType(state.tValue, link.name, project)
        if (proxyReturnType != null) {
            return transitionToHigherOrder(state, proxyReturnType)
        }
        return processCustomAssertion(link, state, project)
    }

    val returnType = resolveMethodReturnType(state.typeForPropertyResolution, link.name, project) ?: return null
    return ChainState(
        tOriginal = state.tOriginal,
        tValue = returnType,
        isExpectation = false,
    )
}

private fun processCustomAssertion(
    link: ChainLink.Method,
    state: ChainState,
    project: Project,
): ChainState {
    val narrowingFqn = getCustomExpectationNarrowingType(link.name, project)
    if (narrowingFqn != null) {
        val narrowedType = narrowTypeByInheritance(state.tValue, narrowingFqn, project)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

private fun transitionToHigherOrder(
    state: ChainState,
    newTValue: PhpType,
): ChainState =
    ChainState(
        tOriginal = if (state.isExpectation) state.tValue else state.tOriginal,
        tValue = newTValue,
        isExpectation = false,
        hasPassedAssertion = false,
        isNegated = false,
    )

fun buildResultType(state: ChainState): PhpType {
    val fqn = if (state.isExpectation) EXPECTATION_FQN else HIGHER_ORDER_FQN
    val tValue = if (state.isExpectation) state.tValue else state.effectiveTValue
    val cleanTypes = tValue.cleanTypes()
    if (cleanTypes.isEmpty()) return PhpType().add(fqn)
    val unionParam = PhpType.joinUnionParts(cleanTypes)
    return PhpType.createParametrized(fqn, unionParam)
}
