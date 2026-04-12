package com.github.imsuperlative.intellijpesttyped.common

import com.intellij.psi.PsiElement
import com.intellij.psi.PsiWhiteSpace
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.documentation.phpdoc.psi.PhpDocComment
import com.jetbrains.php.lang.documentation.phpdoc.psi.tags.PhpDocTag
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.impl.FunctionReferenceImpl
import com.jetbrains.php.lang.psi.elements.impl.MethodReferenceImpl

const val PEST_TYPE_TAG = "@pest-type"

fun isExpectExtendCall(reference: MethodReferenceImpl): Boolean {
    if (reference.name != "extend") return false
    val receiver = reference.firstChild as? FunctionReferenceImpl ?: return false
    return receiver.name == "expect"
}

fun extractExtendName(reference: MethodReference): String? = reference.firstStringArg()

/** Check if a PhpDocTag is a `@pest-type` tag. */
fun PhpDocTag.isPestTypeTag(): Boolean = name == PEST_TYPE_TAG

/** Extract the raw type value from a `@pest-type` tag, or null if empty. */
fun PhpDocTag.pestTypeValue(): String? {
    val value = tagValue.trim()
    return value.ifEmpty { null }
}

/**
 * Extract the narrowing type from a `@pest-type` PHPDoc tag preceding the given reference.
 * Returns the raw type value (not yet resolved to FQN).
 */
fun extractNarrowingAnnotation(reference: MethodReference): String? {
    val docComment = findPrecedingDocComment(reference) ?: return null
    val tag = docComment.getTagElementsByName(PEST_TYPE_TAG).firstOrNull() ?: return null
    return tag.pestTypeValue()
}

/**
 * Walk up the PSI tree from the element, checking at each level
 * for a preceding \[PhpDocComment] sibling (skipping whitespace).
 */
private fun findPrecedingDocComment(element: PsiElement): PhpDocComment? {
    var current: PsiElement = element
    while (true) {
        val sibling = PsiTreeUtil.skipSiblingsBackward(current, PsiWhiteSpace::class.java)
        if (sibling is PhpDocComment) return sibling
        current = current.parent ?: return null
    }
}
