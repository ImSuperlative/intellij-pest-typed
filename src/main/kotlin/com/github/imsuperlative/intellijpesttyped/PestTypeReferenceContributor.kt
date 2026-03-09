package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.util.TextRange
import com.intellij.patterns.PlatformPatterns
import com.intellij.psi.*
import com.intellij.util.ProcessingContext
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.documentation.phpdoc.psi.tags.PhpDocTag

/**
 * Injects class/namespace references into `@pest-type \App\Models\Event` doc tag values.
 *
 * Each identifier segment resolves to its partial FQN, matching standard PHPStorm behavior:
 * - `Database` in `\Illuminate\Database\Eloquent\Model` → "Choose Declaration" popup
 * - `Model` → navigates directly to the class
 */
class PestTypeReferenceContributor : PsiReferenceContributor() {

    override fun registerReferenceProviders(registrar: PsiReferenceRegistrar) {
        registrar.registerReferenceProvider(
            PlatformPatterns.psiElement().withElementType(PlatformPatterns.elementType()
                .with(object : com.intellij.patterns.PatternCondition<com.intellij.psi.tree.IElementType>("docIdentifier") {
                    override fun accepts(t: com.intellij.psi.tree.IElementType, context: ProcessingContext?): Boolean {
                        return isDocIdentifier(t)
                    }
                })),
            PestTypeReferenceProvider()
        )
    }
}

private fun isDocIdentifier(elementType: com.intellij.psi.tree.IElementType): Boolean =
    elementType.toString() == "DOC_IDENTIFIER"

private fun isDocTagValue(element: PsiElement): Boolean =
    element.node?.elementType?.toString() == "PhpDocTagValue"

private class PestTypeReferenceProvider : PsiReferenceProvider() {

    override fun getReferencesByElement(element: PsiElement, context: ProcessingContext): Array<PsiReference> {
        val tagValue = element.parent ?: return PsiReference.EMPTY_ARRAY
        if (!isDocTagValue(tagValue)) return PsiReference.EMPTY_ARRAY

        val tag = tagValue.parent as? PhpDocTag ?: return PsiReference.EMPTY_ARRAY
        if (tag.name != "@pest-type") return PsiReference.EMPTY_ARRAY

        if (isFirstSegment(element)) return PsiReference.EMPTY_ARRAY

        val partialFqn = buildFqnUpToSegment(element)
        if (partialFqn.isEmpty()) return PsiReference.EMPTY_ARRAY

        return arrayOf(PestTypeClassReference(element, TextRange(0, element.textLength), partialFqn))
    }

    private fun isFirstSegment(identifier: PsiElement): Boolean {
        var sibling = identifier.prevSibling
        while (sibling != null) {
            if (isDocIdentifier(sibling)) return false
            sibling = sibling.prevSibling
        }
        return true
    }

    private fun isDocIdentifier(element: PsiElement): Boolean =
        element.node?.elementType?.toString() == "DOC_IDENTIFIER"

    /**
     * Build the FQN up to and including this segment by collecting
     * preceding DOC_IDENTIFIER tokens.
     *
     * For `\Illuminate\Database\Eloquent\Model`:
     * - On "Illuminate": `\Illuminate`
     * - On "Database": `\Illuminate\Database`
     * - On "Eloquent": `\Illuminate\Database\Eloquent`
     * - On "Model": `\Illuminate\Database\Eloquent\Model`
     */
    private fun buildFqnUpToSegment(identifier: PsiElement): String {
        val parts = mutableListOf(identifier.text)

        var sibling = identifier.prevSibling
        while (sibling != null) {
            when (sibling.node?.elementType?.toString()) {
                "DOC_NAMESPACE" -> { /* backslash separator — skip */ }
                "DOC_IDENTIFIER" -> parts.add(0, sibling.text)
                else -> break
            }
            sibling = sibling.prevSibling
        }

        return "\\" + parts.joinToString("\\")
    }
}

private class PestTypeClassReference(
    element: PsiElement,
    range: TextRange,
    private val fqn: String
) : PsiPolyVariantReferenceBase<PsiElement>(element, range, true) {

    override fun multiResolve(incompleteCode: Boolean): Array<ResolveResult> {
        val phpIndex = PhpIndex.getInstance(element.project)

        val classes = phpIndex.getAnyByFQN(fqn)
        if (classes.isNotEmpty()) {
            return classes.map { PsiElementResolveResult(it) }.toTypedArray()
        }

        val namespaces = phpIndex.getNamespacesByName(fqn)
        if (namespaces.isNotEmpty()) {
            return namespaces.map { PsiElementResolveResult(it) }.toTypedArray()
        }

        return ResolveResult.EMPTY_ARRAY
    }

    override fun getVariants(): Array<Any> = emptyArray()
}