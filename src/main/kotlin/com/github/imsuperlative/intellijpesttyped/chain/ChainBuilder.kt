package com.github.imsuperlative.intellijpesttyped.chain

import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.psi.elements.ClassConstantReference
import com.jetbrains.php.lang.psi.elements.ClassReference
import com.jetbrains.php.lang.psi.elements.FieldReference
import com.jetbrains.php.lang.psi.elements.Function
import com.jetbrains.php.lang.psi.elements.FunctionReference
import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.ParenthesizedExpression
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.PhpTypedElement
import com.jetbrains.php.lang.psi.elements.Variable
import com.jetbrains.php.lang.psi.resolve.types.PhpType

fun buildChain(element: PsiElement): List<ChainLink>? {
    val links = mutableListOf<ChainLink>()
    var current: PsiElement = element

    while (true) {
        val step = walkStep(current) ?: return null
        if (step.link != null) links.add(0, step.link)
        current = step.next ?: return links
    }
}

private data class WalkStep(
    val link: ChainLink?,
    val next: PsiElement?,
)

private fun walkStep(current: PsiElement): WalkStep? =
    when (current) {
        is FieldReference -> walkField(current)
        is MethodReference -> walkMethod(current)
        is FunctionReference -> walkExpect(current)
        is ParenthesizedExpression -> WalkStep(null, current.firstPsiChild)
        is Variable -> walkVariable(current)
        else -> null
    }

private fun walkField(ref: FieldReference): WalkStep? {
    val name = ref.name ?: return null
    return WalkStep(ChainLink.Property(name), ref.classReference)
}

private fun walkMethod(ref: MethodReference): WalkStep? {
    val name = ref.name ?: return null
    return WalkStep(ChainLink.Method(name, ref), ref.classReference)
}

private fun walkExpect(ref: FunctionReference): WalkStep? {
    if (ref.name != "expect") return null
    val argType = resolvedArgType(ref) ?: return null
    return WalkStep(ChainLink.Expect(argType), null)
}

private fun walkVariable(variable: Variable): WalkStep? {
    val closure = PsiTreeUtil.getParentOfType(variable, Function::class.java) ?: return null
    if (closure.parameters.firstOrNull()?.name != variable.name) return null
    val type = resolveClosureValueType(closure) ?: return null
    return WalkStep(ChainLink.Expect(type), null)
}

// Foo::class → treat as PhpType(\Foo) rather than resolving the string literal "Foo"
private fun resolvedArgType(expectCall: FunctionReference): PhpType? {
    val arg = expectCall.parameters.firstOrNull() ?: return null

    if (arg is ClassConstantReference && arg.name == PhpClass.CLASS) {
        val fqn = (arg.classReference as? ClassReference)?.fqn ?: return null
        return PhpType().add(fqn)
    }

    return (arg as? PhpTypedElement)?.type?.global(expectCall.project)
}
