package com.github.imsuperlative.intellijpesttyped.chain

import com.github.imsuperlative.intellijpesttyped.common.resolvedTypes
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.PhpLangUtil
import com.jetbrains.php.lang.psi.elements.ClassConstantReference
import com.jetbrains.php.lang.psi.elements.ClassReference
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.resolve.types.PhpType

/**
 * For iterable types (arrays, Collections, etc.), extract the element/value type.
 * Tries array syntax (`Type[]`), generic syntax (`Collection<int, Type>`),
 * then collection class methods (`current()`, `first()`, etc.).
 */
fun extractIterableValueType(
    type: PhpType,
    project: Project,
): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)

    for (typeName in type.resolvedTypes()) {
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
private fun extractFromCollectionClass(
    typeName: String,
    phpIndex: PhpIndex,
): PhpType? {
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
        val concreteType =
            method.type
                .filterNull()
                .filterMixed()
                .filterOut { isSelfOrStaticType(it) || PhpType.isSignedType(it) }
        if (!concreteType.isEmpty) return concreteType
    }
    return null
}

private fun isSelfOrStaticType(typeName: String): Boolean = PhpLangUtil.isSelfReference(typeName) || PhpLangUtil.isStaticReference(typeName)

/**
 * Extract the class FQN from a `toBeInstanceOf(Foo::class)` call argument.
 */
fun extractClassFqnFromArgument(element: PsiElement?): String? {
    val methodRef = element as? MethodReference ?: return null
    val arg = methodRef.parameters.firstOrNull() ?: return null

    if (arg is ClassConstantReference && arg.name == PhpClass.CLASS) {
        val classRef = arg.classReference
        if (classRef is ClassReference) return classRef.fqn
    }

    return null
}

/**
 * Narrow a union type by class inheritance. Keeps existing types that are
 * the target class or a subclass of it (preserving generics and array suffixes).
 * Falls back to the raw FQN if no existing types match.
 */
fun narrowTypeByInheritance(
    existingType: PhpType,
    targetFqn: String,
    project: Project,
): PhpType {
    val phpIndex = PhpIndex.getInstance(project)
    val result = PhpType()

    for (typeName in existingType.resolvedTypes()) {
        val baseFqn = PhpType.unpluralize(PhpType.removeParametrisedType(typeName))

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
fun narrowTypeByPrimitives(
    existingType: PhpType,
    targetTypes: Set<String>,
): PhpType {
    val result = PhpType()
    for (typeName in existingType.resolvedTypes()) {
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

fun resolvePropertyType(
    type: PhpType,
    propertyName: String,
    project: Project,
): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)
    for (typeName in type.resolvedTypes()) {
        val fqn = PhpType.removeParametrisedType(typeName)
        val result = resolvePropertyFromClasses(phpIndex.getAnyByFQN(fqn), propertyName)
        if (result != null) return result
    }
    return null
}

private fun resolvePropertyFromClasses(
    classes: Collection<PhpClass>,
    propertyName: String,
): PhpType? {
    for (phpClass in classes) {
        val fromDeclared = phpClass.findFieldByName(propertyName, false)
        if (fromDeclared != null) return fromDeclared.type

        // getFields() includes @property/@property-read doc annotations
        val fromDocTag = phpClass.fields.firstOrNull { it.name == propertyName }
        if (fromDocTag != null) return fromDocTag.type
    }
    return null
}

fun resolveMethodReturnType(
    type: PhpType,
    methodName: String,
    project: Project,
): PhpType? {
    val phpIndex = PhpIndex.getInstance(project)
    for (typeName in type.resolvedTypes()) {
        val fqn = PhpType.removeParametrisedType(typeName)
        val result = resolveMethodFromClasses(phpIndex.getAnyByFQN(fqn), methodName)
        if (result != null) return result
    }
    return null
}

private fun resolveMethodFromClasses(
    classes: Collection<PhpClass>,
    methodName: String,
): PhpType? {
    for (phpClass in classes) {
        val method = phpClass.findMethodByName(methodName)
        if (method != null) return method.type
    }
    return null
}
