package com.github.imsuperlative.intellijpesttyped

import com.intellij.DynamicBundle
import org.jetbrains.annotations.Nls
import org.jetbrains.annotations.PropertyKey
import java.util.function.Supplier

private const val BUNDLE = "messages.PestTypedBundle"

object PestTypedBundle : DynamicBundle(BUNDLE) {
    private val INSTANCE =
        DynamicBundle(
            PestTypedBundle::class.java,
            BUNDLE,
        )

    fun message(
        @PropertyKey(resourceBundle = BUNDLE) key: String,
        vararg params: Any,
    ): @Nls String = INSTANCE.getMessage(key, *params)

    fun lazyMessage(
        @PropertyKey(resourceBundle = BUNDLE) key: String,
        vararg params: Any,
    ): Supplier<@Nls String> = INSTANCE.getLazyMessage(key, *params)
}
