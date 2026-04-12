package com.github.imsuperlative.intellijpesttyped.hints

import com.github.imsuperlative.intellijpesttyped.chain.resolveClosureValueType
import com.github.imsuperlative.intellijpesttyped.common.CLOSURE_PARAM_METHODS
import com.intellij.codeInsight.hints.declarative.HintFormat
import com.intellij.codeInsight.hints.declarative.InlayHintsCollector
import com.intellij.codeInsight.hints.declarative.InlayHintsProvider
import com.intellij.codeInsight.hints.declarative.InlayTreeSink
import com.intellij.codeInsight.hints.declarative.InlineInlayPosition
import com.intellij.codeInsight.hints.declarative.SharedBypassCollector
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.DumbService
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.psi.elements.Function
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.Parameter
import com.jetbrains.php.lang.psi.resolve.types.PhpType

/**
 * Shows inlay hints for inferred types on closure parameters
 * in Pest expectation methods: `scoped()`, `each()`, `sequence()`.
 *
 * e.g. `expect($user)->form->scoped(function ($form▍: Expectation<Form>) {});`
 */
class PestClosureParamInlayHintsProvider : InlayHintsProvider {
    override fun createCollector(
        file: PsiFile,
        editor: Editor,
    ): InlayHintsCollector = Collector()

    private class Collector : SharedBypassCollector {
        override fun collectFromElement(
            element: PsiElement,
            sink: InlayTreeSink,
        ) {
            val closure = element as? Function ?: return
            if (DumbService.isDumb(closure.project)) return
            if (!isPestClosureParam(closure)) return

            val tValue = resolveClosureValueType(closure) ?: return
            val displayType = tValue.displayOrNull(closure.project) ?: return

            closure.parameters
                .firstOrNull()
                ?.takeIf { !hasExplicitType(it) }
                ?.let { param -> addTypeHint(sink, param, displayType) }
        }
    }
}

private fun isPestClosureParam(closure: Function): Boolean {
    val methodRef = PsiTreeUtil.getParentOfType(closure, MethodReference::class.java) ?: return false
    return methodRef.name in CLOSURE_PARAM_METHODS
}

private fun hasExplicitType(param: Parameter): Boolean = !param.declaredType.isAmbiguous

private fun PhpType.displayOrNull(project: com.intellij.openapi.project.Project): String? {
    val resolved = global(project)
    if (resolved.isEmpty || resolved.isAmbiguous) return null
    return resolved.toStringRelativized("\\")
}

private fun addTypeHint(
    sink: InlayTreeSink,
    param: Parameter,
    typeText: String,
) {
    sink.addPresentation(
        InlineInlayPosition(param.textRange.endOffset, true),
        hintFormat = HintFormat.default,
    ) {
        text(": $typeText")
    }
}
