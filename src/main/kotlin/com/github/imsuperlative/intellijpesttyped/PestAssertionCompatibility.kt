package com.github.imsuperlative.intellijpesttyped

import com.github.imsuperlative.intellijpesttyped.common.cleanTypes
import com.github.imsuperlative.intellijpesttyped.common.resolvedTypes
import com.intellij.openapi.project.Project
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.psi.resolve.types.PhpType

data class AssertionRule(
    /** Types we KNOW are compatible — primitives and built-in types only. */
    val compatibleTypes: Set<String>,
    val messageKey: String = "",
    /** Objects (class instances) may satisfy this assertion through interfaces we can't always resolve statically. */
    val objectsMayBeCompatible: Boolean = false,
    val alwaysValid: Boolean = false,
    /** The type(s) the value narrows to after this assertion passes. Null means no narrowing. */
    val narrowsTo: Set<String>? = null,
)

object PestAssertionCompatibility {
    private val RULES: Map<String, AssertionRule> =
        mapOf(
            // --- Type assertions ---
            "toBeString" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.never.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toBeInt" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._INT),
                    messageKey = "inspection.assertion.never.int",
                    narrowsTo = setOf(PhpType._INT),
                ),
            "toBeBool" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._BOOL, PhpType._TRUE, PhpType._FALSE),
                    messageKey = "inspection.assertion.never.bool",
                    narrowsTo = setOf(PhpType._BOOL),
                ),
            "toBeFloat" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._FLOAT),
                    messageKey = "inspection.assertion.never.float",
                    narrowsTo = setOf(PhpType._FLOAT),
                ),
            "toBeNull" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._NULL),
                    messageKey = "inspection.assertion.never.null",
                    narrowsTo = setOf(PhpType._NULL),
                ),
            "toBeArray" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.never.array",
                    narrowsTo = setOf(PhpType._ARRAY),
                ),
            "toBeObject" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._OBJECT),
                    messageKey = "inspection.assertion.never.object",
                    objectsMayBeCompatible = true,
                    narrowsTo = setOf(PhpType._OBJECT),
                ),
            "toBeCallable" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._CALLABLE, PhpType._CLOSURE),
                    messageKey = "inspection.assertion.never.callable",
                    objectsMayBeCompatible = true,
                    narrowsTo = setOf(PhpType._CALLABLE),
                ),
            "toBeNumeric" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._INT, PhpType._FLOAT, PhpType._STRING),
                    messageKey = "inspection.assertion.never.numeric",
                ),
            "toBeEmpty" to
                AssertionRule(
                    compatibleTypes = emptySet(),
                    alwaysValid = true,
                ),
            "toBeTrue" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._BOOL, PhpType._TRUE),
                    messageKey = "inspection.assertion.never.true",
                    narrowsTo = setOf(PhpType._TRUE),
                ),
            "toBeFalse" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._BOOL, PhpType._FALSE),
                    messageKey = "inspection.assertion.never.false",
                    narrowsTo = setOf(PhpType._FALSE),
                ),
            "toBeIterable" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ITERABLE, PhpType._ARRAY),
                    messageKey = "inspection.assertion.never.iterable",
                    objectsMayBeCompatible = true,
                    narrowsTo = setOf(PhpType._ITERABLE),
                ),
            "toBeScalar" to
                AssertionRule(
                    compatibleTypes =
                        setOf(
                            PhpType._STRING,
                            PhpType._INT,
                            PhpType._FLOAT,
                            PhpType._BOOL,
                            PhpType._TRUE,
                            PhpType._FALSE,
                        ),
                    messageKey = "inspection.assertion.never.scalar",
                ),
            "toBeResource" to
                AssertionRule(
                    compatibleTypes = setOf("\\resource"),
                    messageKey = "inspection.assertion.never.resource",
                ),
            // --- String assertions ---
            "toStartWith" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toEndWith" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toMatch" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toBeUrl" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toBeUuid" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toBeDigits" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING, PhpType._INT),
                    messageKey = "inspection.assertion.requires.string.or.int",
                ),
            "toBeJson" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            "toBeSlug" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING),
                    messageKey = "inspection.assertion.requires.string",
                    narrowsTo = setOf(PhpType._STRING),
                ),
            // --- Container/iterable assertions ---
            "toContain" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING, PhpType._ARRAY, PhpType._ITERABLE),
                    messageKey = "inspection.assertion.never.iterable.or.string",
                    objectsMayBeCompatible = true,
                ),
            "toContainOnlyInstancesOf" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
                    messageKey = "inspection.assertion.never.iterable",
                    objectsMayBeCompatible = true,
                ),
            "toHaveCount" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.never.countable",
                    objectsMayBeCompatible = true,
                ),
            "toHaveLength" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._STRING, PhpType._ARRAY),
                    messageKey = "inspection.assertion.has.no.length",
                    objectsMayBeCompatible = true,
                ),
            "toHaveSameSize" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
                    messageKey = "inspection.assertion.never.countable",
                    objectsMayBeCompatible = true,
                ),
            "toHaveProperty" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._OBJECT, PhpType._ARRAY),
                    messageKey = "inspection.assertion.has.no.properties",
                    objectsMayBeCompatible = true,
                ),
            "toHaveKey" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.has.no.keys",
                    objectsMayBeCompatible = true,
                ),
            "toHaveSnakeCaseKeys" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.requires.array",
                    objectsMayBeCompatible = true,
                ),
            "toHaveKebabCaseKeys" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.requires.array",
                    objectsMayBeCompatible = true,
                ),
            "toHaveCamelCaseKeys" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.requires.array",
                    objectsMayBeCompatible = true,
                ),
            "toHaveStudlyCaseKeys" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.requires.array",
                    objectsMayBeCompatible = true,
                ),
            "toMatchArray" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
                    messageKey = "inspection.assertion.never.array",
                    objectsMayBeCompatible = true,
                ),
            // --- Other ---
            "toThrow" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._CALLABLE, PhpType._CLOSURE),
                    messageKey = "inspection.assertion.requires.callable",
                    objectsMayBeCompatible = true,
                ),
            "toBeInstanceOf" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._OBJECT),
                    messageKey = "inspection.assertion.never.object",
                    objectsMayBeCompatible = true,
                ),
            "toBeList" to
                AssertionRule(
                    compatibleTypes = setOf(PhpType._ARRAY),
                    messageKey = "inspection.assertion.requires.array",
                    narrowsTo = setOf(PhpType._ARRAY),
                ),
            "toMatchSnapshot" to
                AssertionRule(
                    compatibleTypes = emptySet(),
                    alwaysValid = true,
                ),
        )

    fun getRule(assertionMethod: String): AssertionRule? = RULES[assertionMethod]

    /**
     * Only returns false when we're CERTAIN an assertion is impossible.
     * When in doubt (unresolved types, mixed, objects with interface potential), returns true.
     */
    fun isCompatible(
        assertionMethod: String,
        valueType: PhpType,
        project: Project,
    ): Boolean {
        val rule = RULES[assertionMethod] ?: return true
        if (rule.alwaysValid) return true

        val types = valueType.resolvedTypes()
        if (types.isEmpty()) return true

        if (types.any { isNullType(it) && PhpType._NULL in rule.compatibleTypes }) return true

        val concreteTypes = types.filter { !isNullType(it) }
        if (concreteTypes.isEmpty()) return false

        return concreteTypes.any { isTypeCompatible(it, rule, project) }
    }

    private fun isTypeCompatible(
        typeName: String,
        rule: AssertionRule,
        project: Project,
    ): Boolean {
        val baseType = PhpType.removeParametrisedType(typeName)
        if (PhpType.isMixedType(baseType)) return true
        if (baseType in rule.compatibleTypes) return true
        if (isTypedArray(baseType) && PhpType._ARRAY in rule.compatibleTypes) return true
        return isClassInstance(baseType, project) && rule.objectsMayBeCompatible
    }

    fun formatTypeName(type: PhpType): String {
        val clean = type.cleanTypes().fold(PhpType()) { acc, t -> acc.add(t) }
        val resolved = clean.toStringResolved()
        return resolved.ifEmpty { "unresolved type" }
    }

    private fun isNullType(typeName: String): Boolean = typeName == PhpType._NULL || typeName == "null"

    private fun isTypedArray(typeName: String): Boolean = PhpType.isPluralType(typeName)

    private fun isClassInstance(
        typeName: String,
        project: Project,
    ): Boolean {
        if (PhpType.isObject(typeName)) return true
        return PhpIndex.getInstance(project).getAnyByFQN(typeName).isNotEmpty()
    }
}
