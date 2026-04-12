package com.github.imsuperlative.intellijpesttyped.inspections

import com.github.imsuperlative.intellijpesttyped.PestAssertionCompatibility
import com.github.imsuperlative.intellijpesttyped.PestTypedBundle
import com.github.imsuperlative.intellijpesttyped.chain.buildChain
import com.github.imsuperlative.intellijpesttyped.chain.resolveChainUpTo
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.resolve.types.PhpType
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor

class PestAssertionInspection : PhpInspection() {
    override fun getShortName(): String = "PestImpossibleAssertionInspection"

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor {
        return object : PhpElementVisitor() {
            override fun visitPhpMethodReference(reference: MethodReference) {
                val methodName = reference.name ?: return
                val rule = PestAssertionCompatibility.getRule(methodName) ?: return
                if (rule.alwaysValid) return

                val valueType = resolveValueBeforeAssertion(reference) ?: return

                if (!PestAssertionCompatibility.isCompatible(methodName, valueType, reference.project)) {
                    val typeName = PestAssertionCompatibility.formatTypeName(valueType)
                    val highlightElement = reference.nameNode?.psi ?: reference
                    holder.registerProblem(
                        highlightElement,
                        PestTypedBundle.message(rule.messageKey, typeName, methodName),
                    )
                }
            }
        }
    }

    private fun resolveValueBeforeAssertion(reference: MethodReference): PhpType? {
        val chain = buildChain(reference)?.takeIf { it.size >= 2 } ?: return null
        val state = resolveChainUpTo(chain, chain.size - 1, reference.project) ?: return null
        if (state.isNegated) return null
        return state.tValue
    }
}
