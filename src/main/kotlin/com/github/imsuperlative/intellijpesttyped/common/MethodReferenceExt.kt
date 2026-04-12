package com.github.imsuperlative.intellijpesttyped.common

import com.jetbrains.php.lang.psi.elements.MethodReference
import com.jetbrains.php.lang.psi.elements.StringLiteralExpression

/** Extracts the first string argument's contents, e.g. `->method('value')` → `"value"`. */
fun MethodReference.firstStringArg(): String? {
    val first = parameters.firstOrNull() as? StringLiteralExpression ?: return null
    return first.contents
}
