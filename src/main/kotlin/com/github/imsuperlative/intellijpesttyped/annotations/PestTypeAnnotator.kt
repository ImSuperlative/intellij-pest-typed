package com.github.imsuperlative.intellijpesttyped.annotations

import com.github.imsuperlative.intellijpesttyped.common.ClassResolver
import com.github.imsuperlative.intellijpesttyped.common.isPestTypeTag
import com.github.imsuperlative.intellijpesttyped.common.pestTypeValue
import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.documentation.phpdoc.psi.tags.PhpDocTag
import com.jetbrains.php.lang.highlighter.PhpHighlightingData

/**
 * Highlights the class FQN in `@pest-type Order` with the class reference color,
 * matching how PHPStorm highlights class names in standard doc tags like @param/@return.
 */
class PestTypeAnnotator : Annotator {
    override fun annotate(
        element: PsiElement,
        holder: AnnotationHolder,
    ) {
        val tag = element as? PhpDocTag ?: return
        if (!tag.isPestTypeTag()) return

        val rawValue = tag.pestTypeValue() ?: return
        val fqn = ClassResolver.resolve(rawValue, element) ?: return
        if (!classExists(fqn, element)) return

        val range = findValueRange(tag, rawValue) ?: return

        holder
            .newSilentAnnotation(HighlightSeverity.INFORMATION)
            .range(range)
            .textAttributes(PhpHighlightingData.CLASS)
            .create()
    }

    private fun classExists(
        fqn: String,
        context: PsiElement,
    ): Boolean = PhpIndex.getInstance(context.project).getAnyByFQN(fqn).isNotEmpty()

    private fun findValueRange(
        tag: PhpDocTag,
        value: String,
    ): TextRange? {
        val offsetInTag = tag.text.indexOf(value)
        if (offsetInTag < 0) return null
        val start = tag.textRange.startOffset + offsetInTag
        return TextRange(start, start + value.length)
    }
}
