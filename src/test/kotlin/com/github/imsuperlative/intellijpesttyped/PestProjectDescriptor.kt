package com.github.imsuperlative.intellijpesttyped

import com.intellij.openapi.module.Module
import com.intellij.openapi.roots.ContentEntry
import com.intellij.openapi.roots.ModifiableRootModel
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.testFramework.LightProjectDescriptor
import com.intellij.testFramework.PsiTestUtil
import java.io.File
import java.nio.file.Path

/**
 * Shared project descriptors for Pest Typed plugin tests.
 *
 * Vendor stubs are registered as a library (indexed once, stable across
 * test methods). App source is added as a content/source root on the
 * existing model inside configureModule — no separate model commit cycle.
 */
object PestProjectDescriptor {
    private val STUBS_ROOT = File("src/test/testData/stubs").absolutePath

    /**
     * Vendor-only: Pest + Illuminate stubs as libraries.
     * Suitable for type provider and inspection tests.
     */
    val VENDOR_ONLY =
        object : LightProjectDescriptor() {
            override fun configureModule(
                module: Module,
                model: ModifiableRootModel,
                contentEntry: ContentEntry,
            ) {
                addVendorLibraries(model)
            }
        }

    /**
     * Vendor + App source (Models, etc.)
     * Suitable for Eloquent chain tests and integration tests.
     */
    val FULL =
        object : LightProjectDescriptor() {
            override fun configureModule(
                module: Module,
                model: ModifiableRootModel,
                contentEntry: ContentEntry,
            ) {
                addVendorLibraries(model)
                addAppSource(model)
            }
        }

    private fun addVendorLibraries(model: ModifiableRootModel) {
        PsiTestUtil.addLibrary(
            model,
            "pest-vendor",
            "$STUBS_ROOT/vendor",
            "pestphp",
            "illuminate",
            "_laravel_idea",
        )
    }

    private fun addAppSource(model: ModifiableRootModel) {
        val appRoot =
            VfsUtil.findFile(
                Path.of("$STUBS_ROOT/app"),
                true,
            ) ?: error("Missing app test root at $STUBS_ROOT/app")
        model.addContentEntry(appRoot).addSourceFolder(appRoot, false)
    }
}
