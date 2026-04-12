package com.github.imsuperlative.intellijpesttyped.chain

import com.intellij.psi.PsiElement
import com.jetbrains.php.lang.psi.resolve.types.PhpType

sealed class ChainLink {
    data class Expect(
        val argType: PhpType,
    ) : ChainLink()

    data class Property(
        val name: String,
    ) : ChainLink()

    data class Method(
        val name: String,
        val element: PsiElement? = null,
    ) : ChainLink()
}
