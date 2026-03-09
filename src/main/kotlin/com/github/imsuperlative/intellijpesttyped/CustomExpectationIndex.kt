package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiWhiteSpace
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.util.indexing.DataIndexer
import com.intellij.util.indexing.DefaultFileTypeSpecificInputFilter
import com.intellij.util.indexing.FileBasedIndex
import com.intellij.util.indexing.FileBasedIndexExtension
import com.intellij.util.indexing.FileContent
import com.intellij.util.indexing.ID
import com.intellij.util.io.DataExternalizer
import com.intellij.util.io.EnumeratorStringDescriptor
import com.intellij.util.io.KeyDescriptor
import com.jetbrains.php.lang.PhpFileType
import com.jetbrains.php.lang.documentation.phpdoc.psi.PhpDocComment
import com.jetbrains.php.lang.psi.PhpFile
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.StringLiteralExpression
import com.jetbrains.php.lang.psi.elements.impl.FunctionReferenceImpl
import com.jetbrains.php.lang.psi.elements.impl.MethodReferenceImpl
import com.jetbrains.php.lang.psi.stubs.indexes.PhpDepthLimitedRecursiveElementVisitor

/**
 * Indexes `expect()->extend('name', fn() => ...)` calls across the project.
 * Stores the extension name as key and the optional `@pest-type` FQN as value.
 *
 * An empty string value means no narrowing type was specified.
 */
class CustomExpectationIndex : FileBasedIndexExtension<String, String>() {

    companion object {
        val KEY: ID<String, String> = ID.create("pest.typed.custom_expectations")

        fun getAllNames(project: Project): Set<String> =
            FileBasedIndex.getInstance().getAllKeys(KEY, project).toSet()

        /**
         * Returns the narrowing FQN for a custom expectation, or null if
         * the expectation doesn't exist or has no `@pest-type` annotation.
         */
        fun getNarrowingType(name: String, project: Project): String? {
            var result: String? = null
            FileBasedIndex.getInstance().processValues(
                KEY, name, null,
                { _, value ->
                    if (value.isNotEmpty()) {
                        result = value
                        return@processValues false
                    }
                    true
                },
                GlobalSearchScope.projectScope(project)
            )
            return result
        }
    }

    override fun getName(): ID<String, String> = KEY

    override fun getVersion(): Int = 4

    override fun getIndexer(): DataIndexer<String, String, FileContent> {
        return DataIndexer { inputData ->
            val file = inputData.psiFile
            val map = mutableMapOf<String, String>()
            if (file is PhpFile) {
                file.accept(object : PhpDepthLimitedRecursiveElementVisitor() {
                    override fun visitPhpMethodReference(reference: MethodReference) {
                        if (reference is MethodReferenceImpl && isExpectExtendCall(reference)) {
                            val name = extractExtendName(reference) ?: return
                            val narrowingType = extractNarrowingAnnotation(reference)
                            map[name] = narrowingType ?: ""
                        }
                    }
                })
            }
            map
        }
    }

    override fun getKeyDescriptor(): KeyDescriptor<String> = EnumeratorStringDescriptor.INSTANCE

    override fun getValueExternalizer(): DataExternalizer<String> = EnumeratorStringDescriptor.INSTANCE

    override fun getInputFilter(): FileBasedIndex.InputFilter =
        DefaultFileTypeSpecificInputFilter(PhpFileType.INSTANCE)

    override fun dependsOnFileContent(): Boolean = true
}

private fun isExpectExtendCall(reference: MethodReferenceImpl): Boolean {
    if (reference.canonicalText != "extend") return false
    val receiver = reference.firstChild as? FunctionReferenceImpl ?: return false
    return receiver.canonicalText == "expect"
}

private fun extractExtendName(reference: MethodReference): String? {
    val nameArg = reference.getParameter(0) as? StringLiteralExpression ?: return null
    return nameArg.contents
}

private const val PEST_TYPE_TAG = "@pest-type"

/**
 * Extract the FQN from a `@pest-type` PHPDoc tag on the statement preceding the extend call.
 */
private fun extractNarrowingAnnotation(reference: MethodReference): String? {
    val docComment = findPrecedingDocComment(reference) ?: return null
    val tag = docComment.getTagElementsByName(PEST_TYPE_TAG).firstOrNull() ?: return null
    val value = tag.getTagValue().trim()
    if (value.isEmpty()) return null
    return ensureLeadingBackslash(value)
}

/**
 * Walk up the PSI tree from the reference, checking at each level
 * for a preceding [PhpDocComment] sibling (skipping whitespace).
 */
private fun findPrecedingDocComment(element: PsiElement): PhpDocComment? {
    var current: PsiElement = element
    while (true) {
        val sibling = PsiTreeUtil.skipSiblingsBackward(current, PsiWhiteSpace::class.java)
        if (sibling is PhpDocComment) return sibling
        current = current.parent ?: return null
    }
}