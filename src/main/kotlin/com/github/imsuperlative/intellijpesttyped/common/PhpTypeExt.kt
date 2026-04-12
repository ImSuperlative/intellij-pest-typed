package com.github.imsuperlative.intellijpesttyped.common

import com.jetbrains.php.lang.psi.resolve.types.PhpType

/** Returns resolved type strings (with generics), filtering out signed and incomplete types. */
fun PhpType.resolvedTypes(): Set<String> = filterUnknown().typesWithParametrisedParts

/** Filters out signed (unresolved), unknown, and mixed types, returning only clean FQNs. */
fun PhpType.cleanTypes(): Set<String> =
    resolvedTypes()
        .filter { it != PhpType._MIXED }
        .toSet()
