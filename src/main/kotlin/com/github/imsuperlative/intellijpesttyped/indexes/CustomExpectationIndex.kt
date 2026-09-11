package com.github.imsuperlative.intellijpesttyped.indexes

import com.github.imsuperlative.intellijpesttyped.common.extractExtendName
import com.github.imsuperlative.intellijpesttyped.common.extractNarrowingAnnotation
import com.github.imsuperlative.intellijpesttyped.common.isExpectExtendCall
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiRecursiveElementWalkingVisitor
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
import com.jetbrains.php.lang.psi.PhpFile
import com.jetbrains.php.lang.psi.elements.impl.MethodReferenceImpl

private val KEY: ID<String, String> = ID.create("pest.typed.custom_expectations")

/**
 * Indexes `expect()->extend('name', fn() => ...)` calls across the project.
 * Stores the extension name as key and the optional `@pest-type` FQN as value.
 *
 * An empty string value means no narrowing type was specified.
 */
class CustomExpectationIndex : FileBasedIndexExtension<String, String>() {
    override fun getName(): ID<String, String> = KEY

    override fun getVersion(): Int = 6

    override fun getIndexer(): DataIndexer<String, String, FileContent> =
        DataIndexer { inputData ->
            val file = inputData.psiFile
            val map = mutableMapOf<String, String>()
            if (file is PhpFile) {
                file.accept(
                    object : PsiRecursiveElementWalkingVisitor() {
                        override fun visitElement(element: PsiElement) {
                            if (element is MethodReferenceImpl && isExpectExtendCall(element)) {
                                val name = extractExtendName(element)
                                if (name != null) {
                                    val rawType = extractNarrowingAnnotation(element)
                                    val resolvedType =
                                        rawType?.let {
                                            com.github.imsuperlative.intellijpesttyped.common.ClassResolver.resolve(
                                                it,
                                                element,
                                            )
                                        }
                                    map[name] = resolvedType ?: ""
                                }
                            }
                            super.visitElement(element)
                        }
                    },
                )
            }
            map
        }

    override fun getKeyDescriptor(): KeyDescriptor<String> = EnumeratorStringDescriptor.INSTANCE

    override fun getValueExternalizer(): DataExternalizer<String> = EnumeratorStringDescriptor.INSTANCE

    override fun getInputFilter(): FileBasedIndex.InputFilter = DefaultFileTypeSpecificInputFilter(PhpFileType.INSTANCE)

    override fun dependsOnFileContent(): Boolean = true
}

fun getAllCustomExpectationNames(project: Project): Set<String> = FileBasedIndex.getInstance().getAllKeys(KEY, project).toSet()

/**
 * Returns the narrowing FQN for a custom expectation, or null if
 * the expectation doesn't exist or has no `@pest-type` annotation.
 */
fun getCustomExpectationNarrowingType(
    name: String,
    project: Project,
): String? {
    var result: String? = null
    FileBasedIndex.getInstance().processValues(
        KEY,
        name,
        null,
        { _, value ->
            if (value.isNotEmpty()) {
                result = value
                return@processValues false
            }
            true
        },
        GlobalSearchScope.projectScope(project),
    )
    return result
}
