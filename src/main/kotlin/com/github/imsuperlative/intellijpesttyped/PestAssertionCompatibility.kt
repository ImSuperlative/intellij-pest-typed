package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.project.Project
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.psi.resolve.types.PhpType

data class AssertionRule(
    /** Types we KNOW are compatible — primitives and built-in types only. */
    val compatibleTypes: Set<String>,
    val message: String,
    /** Objects (class instances) may satisfy this assertion through interfaces we can't always resolve statically. */
    val objectsMayBeCompatible: Boolean = false,
    val alwaysValid: Boolean = false,
    /** The type(s) the value narrows to after this assertion passes. Null means no narrowing. */
    val narrowsTo: Set<String>? = null
)

object PestAssertionCompatibility {

    private val RULES: Map<String, AssertionRule> = mapOf(
        // --- Type assertions ---
        "toBeString" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toBeInt" to AssertionRule(
            compatibleTypes = setOf(PhpType._INT),
            message = "is never an int",
            narrowsTo = setOf(PhpType._INT)
        ),
        "toBeBool" to AssertionRule(
            compatibleTypes = setOf(PhpType._BOOL, PhpType._TRUE, PhpType._FALSE),
            message = "is never a bool",
            narrowsTo = setOf(PhpType._BOOL)
        ),
        "toBeFloat" to AssertionRule(
            compatibleTypes = setOf(PhpType._FLOAT),
            message = "is never a float",
            narrowsTo = setOf(PhpType._FLOAT)
        ),
        "toBeNull" to AssertionRule(
            compatibleTypes = setOf(PhpType._NULL),
            message = "is never null",
            narrowsTo = setOf(PhpType._NULL)
        ),
        "toBeArray" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array",
            narrowsTo = setOf(PhpType._ARRAY)
        ),
        "toBeObject" to AssertionRule(
            compatibleTypes = setOf(PhpType._OBJECT),
            message = "is never an object",
            objectsMayBeCompatible = true,
            narrowsTo = setOf(PhpType._OBJECT)
        ),
        "toBeCallable" to AssertionRule(
            compatibleTypes = setOf(PhpType._CALLABLE, PhpType._CLOSURE),
            message = "is never callable",
            objectsMayBeCompatible = true,
            narrowsTo = setOf(PhpType._CALLABLE)
        ),
        "toBeNumeric" to AssertionRule(
            compatibleTypes = setOf(PhpType._INT, PhpType._FLOAT, PhpType._STRING),
            message = "is never numeric"
        ),
        "toBeEmpty" to AssertionRule(
            compatibleTypes = emptySet(),
            message = "",
            alwaysValid = true
        ),
        "toBeTrue" to AssertionRule(
            compatibleTypes = setOf(PhpType._BOOL, PhpType._TRUE),
            message = "is never true",
            narrowsTo = setOf(PhpType._TRUE)
        ),
        "toBeFalse" to AssertionRule(
            compatibleTypes = setOf(PhpType._BOOL, PhpType._FALSE),
            message = "is never false",
            narrowsTo = setOf(PhpType._FALSE)
        ),
        "toBeIterable" to AssertionRule(
            compatibleTypes = setOf(PhpType._ITERABLE, PhpType._ARRAY),
            message = "is never iterable",
            objectsMayBeCompatible = true,
            narrowsTo = setOf(PhpType._ITERABLE)
        ),
        "toBeScalar" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING, PhpType._INT, PhpType._FLOAT, PhpType._BOOL, PhpType._TRUE, PhpType._FALSE),
            message = "is never scalar"
        ),
        "toBeResource" to AssertionRule(
            compatibleTypes = setOf("\\resource"),
            message = "is never a resource"
        ),

        // --- String assertions ---
        "toStartWith" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toStartWith requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toEndWith" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toEndWith requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toMatch" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toMatch requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toBeUrl" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toBeUrl requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toBeUuid" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toBeUuid requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toBeDigits" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING, PhpType._INT),
            message = "is never a string or int (toBeDigits requires string or int)"
        ),
        "toBeJson" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toBeJson requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),
        "toBeSlug" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING),
            message = "is never a string (toBeSlug requires string)",
            narrowsTo = setOf(PhpType._STRING)
        ),

        // --- Container/iterable assertions ---
        "toContain" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING, PhpType._ARRAY, PhpType._ITERABLE),
            message = "is never iterable or string",
            objectsMayBeCompatible = true
        ),
        "toContainOnlyInstancesOf" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
            message = "is never iterable",
            objectsMayBeCompatible = true
        ),
        "toHaveCount" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never countable",
            objectsMayBeCompatible = true
        ),
        "toHaveLength" to AssertionRule(
            compatibleTypes = setOf(PhpType._STRING, PhpType._ARRAY),
            message = "has no length",
            objectsMayBeCompatible = true
        ),
        "toHaveSameSize" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
            message = "is never countable",
            objectsMayBeCompatible = true
        ),
        "toHaveProperty" to AssertionRule(
            compatibleTypes = setOf(PhpType._OBJECT, PhpType._ARRAY),
            message = "has no properties",
            objectsMayBeCompatible = true
        ),
        "toHaveKey" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "has no keys",
            objectsMayBeCompatible = true
        ),
        "toHaveSnakeCaseKeys" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array (toHaveSnakeCaseKeys requires array)",
            objectsMayBeCompatible = true
        ),
        "toHaveKebabCaseKeys" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array (toHaveKebabCaseKeys requires array)",
            objectsMayBeCompatible = true
        ),
        "toHaveCamelCaseKeys" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array (toHaveCamelCaseKeys requires array)",
            objectsMayBeCompatible = true
        ),
        "toHaveStudlyCaseKeys" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array (toHaveStudlyCaseKeys requires array)",
            objectsMayBeCompatible = true
        ),
        "toMatchArray" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY, PhpType._ITERABLE),
            message = "is never an array",
            objectsMayBeCompatible = true
        ),

        // --- Other ---
        "toThrow" to AssertionRule(
            compatibleTypes = setOf(PhpType._CALLABLE, PhpType._CLOSURE),
            message = "is never a callable (toThrow requires callable)",
            objectsMayBeCompatible = true
        ),
        "toBeInstanceOf" to AssertionRule(
            compatibleTypes = setOf(PhpType._OBJECT),
            message = "is never an object",
            objectsMayBeCompatible = true
        ),
        "toBeList" to AssertionRule(
            compatibleTypes = setOf(PhpType._ARRAY),
            message = "is never an array (toBeList requires array)",
            narrowsTo = setOf(PhpType._ARRAY)
        ),
        "toMatchSnapshot" to AssertionRule(
            compatibleTypes = emptySet(),
            message = "",
            alwaysValid = true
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
        project: Project
    ): Boolean {
        val rule = RULES[assertionMethod] ?: return true
        if (rule.alwaysValid) return true

        val types = valueType.typesWithParametrisedParts
        if (types.isEmpty()) return true

        var hasConcreteType = false

        for (typeName in types) {
            if (isUnresolvableType(typeName)) continue
            if (isNullType(typeName)) {
                if (PhpType._NULL in rule.compatibleTypes) return true
                continue
            }

            hasConcreteType = true
            val baseType = PhpType.removeParametrisedType(typeName)

            if (PhpType.isMixedType(baseType)) return true
            if (baseType in rule.compatibleTypes) return true
            if (isTypedArray(baseType) && PhpType._ARRAY in rule.compatibleTypes) return true
            if (isClassInstance(baseType, project) && rule.objectsMayBeCompatible) return true
        }

        return !hasConcreteType
    }

    fun formatTypeName(type: PhpType): String {
        val concreteNames = type.typesWithParametrisedParts
            .filter { !isUnresolvableType(it) }
        if (concreteNames.isEmpty()) return "unresolved type"
        return concreteNames.joinToString("|") { it.removePrefix("\\") }
    }

    private fun isUnresolvableType(typeName: String): Boolean =
        PhpType.isSignedType(typeName) || typeName.startsWith("?")

    private fun isNullType(typeName: String): Boolean =
        typeName == PhpType._NULL || typeName == "null"

    private fun isTypedArray(typeName: String): Boolean =
        PhpType.isPluralType(typeName)

    private fun isClassInstance(typeName: String, project: Project): Boolean {
        if (PhpType.isObject(typeName)) return true
        return PhpIndex.getInstance(project).getAnyByFQN(typeName).isNotEmpty()
    }
}