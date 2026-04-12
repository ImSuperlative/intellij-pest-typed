package com.github.imsuperlative.intellijpesttyped.common

import com.jetbrains.php.PhpIndex
import com.jetbrains.php.lang.psi.elements.PhpClass

fun PhpIndex.findClassByFqn(fqn: String): PhpClass? = getClassesByFQN(fqn).firstOrNull()
