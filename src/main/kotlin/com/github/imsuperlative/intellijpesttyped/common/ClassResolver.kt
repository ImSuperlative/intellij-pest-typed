package com.github.imsuperlative.intellijpesttyped.common

import com.intellij.psi.PsiElement
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.codeInsight.PhpCodeInsightUtil
import com.jetbrains.php.lang.PhpLangUtil
import com.jetbrains.php.lang.psi.elements.PhpExpression
import com.jetbrains.php.lang.psi.elements.PhpNamespace
import com.jetbrains.php.lang.psi.elements.PhpReference
import com.jetbrains.php.lang.psi.resolve.types.PhpType

/**
 * Resolves PHP class names (short, partial, or full) to fully qualified names.
 */
object ClassResolver {
    /**
     * Resolve a class name to FQN using the import context of the given PSI element.
     *
     * Resolution order:
     * 1. Already FQN (`\App\Models\Order`) → return as-is
     * 2. Imported (`Order` with `use App\Models\Order`) → resolved via imports
     * 3. Partial qualified (`Models\Order`) → resolved via namespace context
     * 4. Fallback → prepend `\`
     */
    fun resolve(
        name: String,
        context: PsiElement,
    ): String? {
        if (!isClassName(name)) return null
        if (PhpLangUtil.isFqn(name)) return name
        return resolveFromImports(name, context)
            ?: resolveFromNamespace(name, context)
            ?: PhpLangUtil.toFQN(name)
    }

    /**
     * Resolve using PhpStorm's full resolution via [PhpReference.fqn].
     * Only works at query-time (not during indexing).
     */
    @Suppress("unused")
    fun fromReference(classRef: PhpExpression): String? = (classRef as? PhpReference)?.fqn

    /**
     * Resolve and verify the class exists in [PhpIndex].
     * Returns the FQN if found, null otherwise.
     */
    @Suppress("unused")
    fun resolveAndVerify(
        name: String,
        context: PsiElement,
        phpIndex: PhpIndex,
    ): String? {
        val fqn = resolve(name, context) ?: return null
        if (phpIndex.getAnyByFQN(fqn).isNotEmpty()) return fqn
        return null
    }

    /**
     * Resolve a short or partial class name using `use` imports in scope.
     */
    fun resolveFromImports(
        name: String,
        context: PsiElement,
    ): String? {
        val imports = getImports(context) ?: return null
        val alias = name.substringBefore(PhpLangUtil.NAMESPACE_SEPARATOR)
        val fqn = imports[alias] ?: return null

        return if (PhpCodeInsightUtil.hasQualifier(name)) {
            PhpLangUtil.concat(fqn, name.substringAfter(PhpLangUtil.NAMESPACE_SEPARATOR))
        } else {
            fqn
        }
    }

    /**
     * Resolve a name relative to the current namespace.
     * e.g. `Invoice` in `namespace App\Models` → `\App\Models\Invoice`
     */
    private fun resolveFromNamespace(
        name: String,
        context: PsiElement,
    ): String? {
        val scope = PhpCodeInsightUtil.findScopeForUseOperator(context) ?: return null
        val namespace = (scope as? PhpNamespace)?.fqn ?: return null
        if (namespace == PhpLangUtil.GLOBAL_NAMESPACE_FQN) return null
        return PhpLangUtil.concat(namespace, name)
    }

    fun getImports(context: PsiElement): Map<String, String>? {
        val scope = PhpCodeInsightUtil.findScopeForUseOperator(context) ?: return null
        return PhpCodeInsightUtil.getAliasesInScope(scope)
    }

    /**
     * Resolve a class name using [PhpIndex] — verifies the class actually exists.
     * Tries FQN first, then raw name as fallback.
     */
    fun resolveWithPhpIndex(
        name: String,
        phpIndex: PhpIndex,
    ): String? {
        if (!isClassName(name)) return null
        val fqn = PhpLangUtil.toFQN(name)
        if (phpIndex.findClassByFqn(fqn) != null) return fqn
        if (PhpLangUtil.isFqn(name)) return null
        return phpIndex.findClassByFqn(name)?.fqn
    }

    fun isClassName(name: String): Boolean = name.isNotEmpty() && !PhpType.isPrimitiveType(name) && !PhpType.isSignedType(name)
}
