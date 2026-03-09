package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.project.DumbService
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.psi.elements.FieldReference
import com.jetbrains.php.lang.psi.elements.Function
import com.jetbrains.php.lang.psi.elements.FunctionReference
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.Parameter
import com.jetbrains.php.lang.psi.elements.PhpNamedElement
import com.jetbrains.php.lang.psi.elements.PhpTypedElement
import com.jetbrains.php.lang.psi.resolve.types.PhpType
import com.jetbrains.php.lang.psi.resolve.types.PhpTypeProvider4

class PestExpectationTypeProvider : PhpTypeProvider4 {

    override fun getKey(): Char = '\u0230'

    override fun getType(element: PsiElement): PhpType? {
        if (DumbService.isDumb(element.project)) return null

        return when (element) {
            is FieldReference -> resolveFieldOrMethod(element)
            is MethodReference -> resolveFieldOrMethod(element)
            is FunctionReference -> resolveExpectCall(element)
            is Parameter -> resolveClosureParameter(element)
            else -> null
        }
    }

    override fun complete(expression: String, project: Project): PhpType? = null

    override fun getBySignature(
        expression: String,
        visited: Set<String>,
        depth: Int,
        project: Project
    ): Collection<PhpNamedElement>? = null

    private fun resolveFieldOrMethod(element: PsiElement): PhpType? {
        val chain = buildChain(element) ?: return null
        if (chain.size < 2) return null
        val state = resolveChain(chain, element.project) ?: return null
        return buildResultType(state)
    }

    private fun resolveExpectCall(element: FunctionReference): PhpType? {
        if (element.name != "expect") return null
        val arg = element.parameters.firstOrNull() as? PhpTypedElement ?: return null
        val argType = arg.type.global(element.project)

        val result = PhpType()
        var hasCleanTypes = false
        for (typeName in argType.typesWithParametrisedParts) {
            if (PhpType.isSignedType(typeName)) continue
            if (typeName == "\\mixed" || typeName == "mixed") continue
            result.add("$EXPECTATION_FQN<$typeName>")
            hasCleanTypes = true
        }
        if (!hasCleanTypes) return null
        return result
    }

    private fun resolveClosureParameter(param: Parameter): PhpType? {
        val closure = PsiTreeUtil.getParentOfType(param, Function::class.java) ?: return null
        if (!isFirstParameter(closure, param)) return null

        val tValue = resolveClosureValueType(closure) ?: return null
        return PhpType().add(EXPECTATION_FQN).add(tValue)
    }

    private fun isFirstParameter(closure: Function, param: Parameter): Boolean {
        val params = closure.parameters
        return params.isNotEmpty() && params[0] === param
    }
}