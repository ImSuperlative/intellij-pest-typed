package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.psi.elements.ClassConstantReference
import com.jetbrains.php.lang.psi.elements.ClassReference
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.FieldReference
import com.jetbrains.php.lang.psi.elements.Function
import com.jetbrains.php.lang.psi.elements.FunctionReference
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.ParenthesizedExpression
import com.jetbrains.php.lang.psi.elements.PhpTypedElement
import com.jetbrains.php.lang.psi.elements.Variable
import com.jetbrains.php.lang.psi.resolve.types.PhpType

sealed class ChainLink {
    data class Expect(val argType: PhpType) : ChainLink()
    data class Property(val name: String) : ChainLink()
    data class Method(val name: String, val element: PsiElement? = null) : ChainLink()
}

data class ChainState(
    val tOriginal: PhpType?,
    val tValue: PhpType,
    val isExpectation: Boolean = false,
    val hasPassedAssertion: Boolean = false,
    val isNegated: Boolean = false
) {
    /**
     * The type to resolve properties/methods from on the underlying value.
     * On Expectation: always tValue (the wrapped type).
     * On HOE after assertion: backtracks to tOriginal (the object we're chaining on).
     */
    val typeForPropertyResolution: PhpType
        get() = if (isExpectation) tValue
                else if (hasPassedAssertion) tOriginal ?: tValue
                else tValue

    /**
     * The type to expose as TValue for the current chain position.
     * On Expectation: always the current tValue.
     * On HOE after assertion: backtracks to tOriginal (the object we're chaining on).
     */
    val effectiveTValue: PhpType
        get() = if (isExpectation) tValue
                else if (hasPassedAssertion && tOriginal != null) tOriginal
                else tValue

    fun afterAssertion(): ChainState =
        if (isExpectation) copy(isNegated = false)
        else copy(hasPassedAssertion = true, isNegated = false)
}

val ASSERTION_METHODS: Set<String> = setOf(
    // Equality & comparison
    "toBe", "toEqual", "toEqualCanonicalizing", "toEqualWithDelta",
    // Boolean
    "toBeTrue", "toBeFalse", "toBeTruthy", "toBeFalsy",
    // Type assertions
    "toBeString", "toBeInt", "toBeFloat", "toBeBool", "toBeNull",
    "toBeNumeric", "toBeObject", "toBeArray", "toBeCallable",
    "toBeIterable", "toBeScalar", "toBeResource",
    "toBeInstanceOf", "toBeJson", "toBeNan", "toBeFinite", "toBeInfinite",
    "toBeEmpty", "toBeDigits", "toBeList", "toBeSlug",
    // Numeric comparison
    "toBeGreaterThan", "toBeGreaterThanOrEqual", "toBeLessThan", "toBeLessThanOrEqual",
    "toBeBetween",
    // String assertions
    "toStartWith", "toEndWith", "toMatch",
    "toBeUppercase", "toBeLowercase", "toBeAlpha", "toBeAlphaNumeric",
    "toBeSnakeCase", "toBeKebabCase", "toBeCamelCase", "toBeStudlyCase",
    "toBeUrl", "toBeUuid",
    // Container assertions
    "toContain", "toContainEqual", "toContainOnlyInstancesOf",
    "toHaveCount", "toHaveLength", "toHaveSameSize",
    "toHaveKey", "toHaveKeys",
    "toHaveProperty", "toHaveProperties",
    "toHaveSnakeCaseKeys", "toHaveKebabCaseKeys", "toHaveCamelCaseKeys", "toHaveStudlyCaseKeys",
    // Structural matching
    "toMatchArray", "toMatchObject", "toMatchConstraint", "toMatchSnapshot", "toBeIn",
    // File/directory
    "toBeFile", "toBeDirectory",
    "toBeReadableFile", "toBeReadableDirectory",
    "toBeWritableFile", "toBeWritableDirectory",
    // Exception
    "toThrow",
    // Class/interface
    "toHaveMethod", "toHaveMethods", "toImplement",
)

val EXPECTATION_CHAIN_METHODS: Set<String> = ASSERTION_METHODS + setOf(
    "scoped", "sequence", "each",
    "and", "dd", "ddWhen", "ddUnless", "dump", "json", "match", "ray", "when", "unless",
)

val CLOSURE_PARAM_METHODS: Set<String> = setOf("scoped", "each", "sequence")

const val EXPECTATION_FQN = "\\Pest\\Expectation"
const val HIGHER_ORDER_FQN = "\\Pest\\Expectations\\HigherOrderExpectation"

fun isIteratingMethod(name: String): Boolean = name == "each" || name == "sequence"

fun ensureLeadingBackslash(fqn: String): String =
    if (fqn.startsWith("\\")) fqn else "\\$fqn"

fun buildChain(element: PsiElement): List<ChainLink>? {
    val links = mutableListOf<ChainLink>()
    var current: PsiElement = element

    while (true) {
        when (current) {
            is FieldReference -> {
                val name = current.name ?: return null
                links.add(0, ChainLink.Property(name))
                current = current.classReference ?: return null
            }
            is MethodReference -> {
                val name = current.name ?: return null
                links.add(0, ChainLink.Method(name, current))
                current = current.classReference ?: return null
            }
            is FunctionReference -> {
                if (current.name != "expect") return null
                val argType = resolvedArgType(current) ?: return null
                links.add(0, ChainLink.Expect(argType))
                return links
            }
            is ParenthesizedExpression -> {
                current = current.firstPsiChild ?: return null
            }
            is Variable -> {
                val closureParamType = resolveClosureParamType(current) ?: return null
                links.add(0, ChainLink.Expect(closureParamType))
                return links
            }
            else -> return null
        }
    }
}

private fun resolvedArgType(expectCall: FunctionReference): PhpType? {
    val arg = expectCall.parameters.firstOrNull() as? PhpTypedElement ?: return null
    return arg.type.global(expectCall.project)
}

/**
 * If the variable is the first parameter of a scoped/each/sequence closure,
 * resolve its type by building the outer chain.
 */
private fun resolveClosureParamType(variable: Variable): PhpType? {
    val closure = PsiTreeUtil.getParentOfType(variable, Function::class.java) ?: return null
    if (!isFirstParameterByName(closure, variable.name)) return null
    return resolveClosureValueType(closure)
}

/**
 * Shared logic: given a closure inside a scoped/each/sequence call,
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

private fun isFirstParameterByName(closure: Function, name: String): Boolean {
    val params = closure.parameters
    return params.isNotEmpty() && params[0].name == name
}

fun resolveChain(chain: List<ChainLink>, project: Project): ChainState? =
    resolveChainUpTo(chain, chain.size, project)

fun resolveChainUpTo(chain: List<ChainLink>, endIndex: Int, project: Project): ChainState? {
    if (chain.isEmpty()) return null
    val expectLink = chain[0] as? ChainLink.Expect ?: return null

    var state = ChainState(
        tOriginal = null,
        tValue = expectLink.argType,
        isExpectation = true
    )

    for (i in 1 until endIndex) {
        state = processLink(chain[i], state, project) ?: return null
    }

    return state
}

fun processLink(link: ChainLink, state: ChainState, project: Project): ChainState? {
    return when (link) {
        is ChainLink.Expect -> null
        is ChainLink.Property -> processProperty(link, state, project)
        is ChainLink.Method -> processMethod(link, state, project)
    }
}

private fun processProperty(link: ChainLink.Property, state: ChainState, project: Project): ChainState? {
    if (link.name == "not") {
        return state.copy(isNegated = !state.isNegated)
    }

    val propType = resolvePropertyType(state.typeForPropertyResolution, link.name, project) ?: return null

    return transitionToHigherOrder(state, propType)
}

private fun processMethod(link: ChainLink.Method, state: ChainState, project: Project): ChainState? {
    return when {
        link.name == "toBeInstanceOf" -> processInstanceOfAssertion(link, state, project)
        link.name in ASSERTION_METHODS -> processNarrowingAssertion(link, state)
        link.name == "and" -> processAndReset(link, project)
        link.name == "scoped" -> processScopedMethod(state)
        isIteratingMethod(link.name) -> state.afterAssertion()
        link.name in EXPECTATION_CHAIN_METHODS -> state.copy(isNegated = false)
        else -> processValueMethodOrCustomAssertion(link, state, project)
    }
}

private fun processInstanceOfAssertion(link: ChainLink.Method, state: ChainState, project: Project): ChainState {
    val targetFqn = extractClassFqnFromArgument(link.element)
    if (targetFqn != null) {
        val narrowedType = narrowTypeByInheritance(state.tValue, targetFqn, project)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

private fun processNarrowingAssertion(link: ChainLink.Method, state: ChainState): ChainState {
    val rule = PestAssertionCompatibility.getRule(link.name)
    if (rule?.narrowsTo != null) {
        val narrowedType = narrowTypeByPrimitives(state.tValue, rule.narrowsTo)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

/** `->and(newValue)` starts a fresh `Expectation<typeof(newValue)>` */
private fun processAndReset(link: ChainLink.Method, project: Project): ChainState {
    val methodRef = link.element as? MethodReference
    val arg = methodRef?.parameters?.firstOrNull() as? PhpTypedElement
    val argType = arg?.type?.global(project) ?: PhpType.MIXED
    return ChainState(tOriginal = null, tValue = argType, isExpectation = true)
}

/** `->scoped()` re-wraps the original object type for the closure */
private fun processScopedMethod(state: ChainState): ChainState = ChainState(
    tOriginal = state.tOriginal,
    tValue = state.tOriginal ?: state.tValue,
    isExpectation = false
)

/**
 * For unknown methods on Expectation: first try proxying to the underlying value's method
 * (Pest proxies via __call to HigherOrderExpectation). If no such method exists, treat it
 * as a custom assertion registered via `expect()->extend()`.
 */
private fun processValueMethodOrCustomAssertion(link: ChainLink.Method, state: ChainState, project: Project): ChainState? {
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
        isExpectation = false
    )
}

private fun processCustomAssertion(link: ChainLink.Method, state: ChainState, project: Project): ChainState {
    val narrowingFqn = CustomExpectationIndex.getNarrowingType(link.name, project)
    if (narrowingFqn != null) {
        val narrowedType = narrowTypeByInheritance(state.tValue, narrowingFqn, project)
        return state.copy(tValue = narrowedType).afterAssertion()
    }
    return state.afterAssertion()
}

private fun transitionToHigherOrder(state: ChainState, newTValue: PhpType): ChainState = ChainState(
    tOriginal = if (state.isExpectation) state.tValue else state.tOriginal,
    tValue = newTValue,
    isExpectation = false,
    hasPassedAssertion = false,
    isNegated = false
)

fun buildResultType(state: ChainState): PhpType {
    val result = PhpType()
    if (state.isExpectation) {
        result.add(EXPECTATION_FQN)
        result.add(state.tValue)
    } else {
        result.add(HIGHER_ORDER_FQN)
        result.add(state.effectiveTValue)
    }
    return result
}

/**
 * For iterable types (arrays, Collections, etc.), extract the element/value type.
 * Tries array syntax (`Type[]`), generic syntax (`Collection<int, Type>`),
 * then collection class methods (`current()`, `first()`, etc.).
 */
fun extractIterableValueType(type: PhpType, project: Project): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)

    for (typeName in type.typesWithParametrisedParts) {
        if (PhpType.isSignedType(typeName)) continue

        val fromArray = extractFromArraySyntax(typeName)
        if (fromArray != null) return fromArray

        val fromGenerics = extractLastGenericParam(typeName)
        if (fromGenerics != null) return fromGenerics

        val fromClass = extractFromCollectionClass(typeName, phpIndex)
        if (fromClass != null) return fromClass
    }

    return null
}

/** `Type[]` → `Type` */
private fun extractFromArraySyntax(typeName: String): PhpType? {
    if (!PhpType.isPluralType(typeName)) return null
    return PhpType().add(PhpType.unpluralize(typeName))
}

/** `Collection<int, Type>` → `Type` (last generic param) */
private fun extractLastGenericParam(typeName: String): PhpType? {
    val params = PhpType.getParametrizedParts(typeName)
    if (params.isEmpty()) return null
    return PhpType().add(params.last().trim())
}

/** Check `current()`, `first()`, `offsetGet()`, `get()` for the element type */
private fun extractFromCollectionClass(typeName: String, phpIndex: PhpIndex): PhpType? {
    val fqn = PhpType.removeParametrisedType(typeName)
    for (phpClass in phpIndex.getAnyByFQN(fqn)) {
        val elementType = extractElementTypeFromClass(phpClass)
        if (elementType != null) return elementType
    }
    return null
}

private val ELEMENT_TYPE_METHODS = listOf("current", "first", "offsetGet", "get")

private fun extractElementTypeFromClass(phpClass: PhpClass): PhpType? {
    for (methodName in ELEMENT_TYPE_METHODS) {
        val method = phpClass.findMethodByName(methodName) ?: continue
        val concreteType = method.type
            .filterNull()
            .filterMixed()
            .filterOut { isSelfOrStaticType(it) || PhpType.isSignedType(it) }
        if (!concreteType.isEmpty) return concreteType
    }
    return null
}

private fun isSelfOrStaticType(typeName: String): Boolean =
    typeName == "\\static" || typeName == "static" || typeName == "\\self" || typeName == "self"

/**
 * Extract the class FQN from a `toBeInstanceOf(Foo::class)` call argument.
 */
private fun extractClassFqnFromArgument(element: PsiElement?): String? {
    val methodRef = element as? MethodReference ?: return null
    val arg = methodRef.parameters.firstOrNull() ?: return null

    if (arg is ClassConstantReference && arg.name == "class") {
        val classRef = arg.classReference
        if (classRef is ClassReference) return classRef.fqn
    }

    return null
}

/**
 * Narrow a union type by class inheritance. Keeps existing types that are
 * the target class or a subclass of it (preserving generics and array suffixes).
 * Falls back to the raw FQN if no existing types match.
 *
 * Example: `Collection<int, Participant>` narrowed by `Collection::class`
 *   → keeps `Collection<int, Participant>` (generics preserved)
 */
private fun narrowTypeByInheritance(existingType: PhpType, targetFqn: String, project: Project): PhpType {
    val phpIndex = PhpIndex.getInstance(project)
    val result = PhpType()

    for (typeName in existingType.typesWithParametrisedParts) {
        if (PhpType.isSignedType(typeName)) continue
        val baseFqn = PhpType.removeParametrisedType(typeName).removeSuffix("[]")

        val isExactMatch = baseFqn == targetFqn
        val isSubclass = PhpType.findSuper(targetFqn, baseFqn, phpIndex)

        if (isExactMatch || isSubclass) {
            result.add(typeName)
        }
    }

    return result.fallbackTo(targetFqn)
}

/**
 * Narrow a union type to only types matching the given primitives.
 * Used by assertions like `toBeString()`, `toBeArray()`, etc.
 * Falls back to the target types directly if no existing types match.
 */
private fun narrowTypeByPrimitives(existingType: PhpType, targetTypes: Set<String>): PhpType {
    val result = PhpType()
    for (typeName in existingType.typesWithParametrisedParts) {
        if (PhpType.isSignedType(typeName) || typeName.startsWith("?")) continue
        val baseType = PhpType.removeParametrisedType(typeName)
        if (baseType in targetTypes) {
            result.add(typeName)
        }
    }
    if (result.isEmpty) {
        for (t in targetTypes) result.add(t)
    }
    return result
}

private fun PhpType.fallbackTo(fqn: String): PhpType {
    if (!this.isEmpty) return this
    return PhpType().add(fqn)
}

fun resolvePropertyType(type: PhpType, propertyName: String, project: Project): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)
    for (typeName in type.typesWithParametrisedParts) {
        if (PhpType.isSignedType(typeName)) continue
        val fqn = PhpType.removeParametrisedType(typeName)
        for (phpClass in phpIndex.getAnyByFQN(fqn)) {
            val fromDeclared = phpClass.findFieldByName(propertyName, false)
            if (fromDeclared != null) return fromDeclared.type

            // getFields() includes @property/@property-read doc annotations
            val fromDocTag = phpClass.getFields().firstOrNull { it.name == propertyName }
            if (fromDocTag != null) return fromDocTag.type
        }
    }
    return null
}

fun resolveMethodReturnType(type: PhpType, methodName: String, project: Project): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)
    for (typeName in type.typesWithParametrisedParts) {
        if (PhpType.isSignedType(typeName)) continue
        val fqn = PhpType.removeParametrisedType(typeName)
        for (phpClass in phpIndex.getAnyByFQN(fqn)) {
            val method = phpClass.findMethodByName(methodName)
            if (method != null) return method.type
        }
    }
    return null
}