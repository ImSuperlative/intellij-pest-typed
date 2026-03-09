package com.github.imsuperlative.intellijpesttyped

import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor

class PestAssertionInspection : PhpInspection() {

    override fun getShortName(): String = "PestImpossibleAssertionInspection"

    override fun buildVisitor(holder: ProblemsHolder, isOnTheFly: Boolean): PsiElementVisitor {
        return object : PhpElementVisitor() {
            override fun visitPhpMethodReference(reference: MethodReference) {
                val methodName = reference.name ?: return
                val rule = PestAssertionCompatibility.getRule(methodName) ?: return
                if (rule.alwaysValid) return

                val chain = buildChain(reference) ?: return
                if (chain.size < 2) return

                // Get chain state just before this method call to know TValue
                val stateBeforeAssertion = resolveChainUpTo(chain, chain.size - 1, reference.project) ?: return
                // If the chain has `not->` before this assertion, don't warn
                if (stateBeforeAssertion.isNegated) return

                // Use tValue directly — effectiveTValue is for property resolution
                // (backtracks to tOriginal), but assertions check the current value type.
                val valueType = stateBeforeAssertion.tValue

                if (!PestAssertionCompatibility.isCompatible(methodName, valueType, reference.project)) {
                    val typeName = PestAssertionCompatibility.formatTypeName(valueType)
                    val highlightElement = reference.nameNode?.psi ?: reference
                    holder.registerProblem(highlightElement, "'$typeName' ${rule.message}")
                }
            }
        }
    }
}