package com.github.imsuperlative.intellijpesttyped.profile

import com.github.imsuperlative.intellijpesttyped.PestTypedBundle
import com.intellij.execution.Executor
import com.intellij.icons.AllIcons
import com.intellij.openapi.util.IconLoader.getDisabledIcon
import com.intellij.openapi.util.text.StringUtil
import com.intellij.openapi.util.text.TextWithMnemonic
import com.intellij.openapi.wm.ToolWindowId
import org.jetbrains.annotations.NonNls
import javax.swing.Icon

class PestProfileTestExecutor : Executor() {
    companion object {
        const val EXECUTOR_ID: @NonNls String = "PestProfileTestExecutor"
        const val CONTEXT_ACTION_ID: @NonNls String = "PestRunWithProfile"
    }

    override fun getToolWindowId(): String = ToolWindowId.RUN

    override fun getToolWindowIcon(): Icon = AllIcons.Toolwindows.ToolWindowRun

    override fun getIcon(): Icon = AllIcons.Actions.Profile

    override fun getRerunIcon(): Icon = AllIcons.Actions.Rerun

    override fun getDisabledIcon(): Icon = getDisabledIcon(icon)

    override fun getDescription(): String = PestTypedBundle.message("executor.profile.description")

    override fun getActionName(): String = PestTypedBundle.message("executor.profile.action.name")

    override fun getId(): String = EXECUTOR_ID

    override fun getStartActionText(): String = PestTypedBundle.message("executor.profile.start.action.text")

    override fun getStartActionText(configurationName: String): String {
        val configName =
            if (StringUtil.isEmpty(configurationName)) "" else " '${shortenNameIfNeeded(configurationName)}'"
        return TextWithMnemonic
            .parse(PestTypedBundle.message("executor.profile.start.action.text.with.config"))
            .replaceFirst("%s", configName)
            .toString()
    }

    override fun getContextActionId(): String = CONTEXT_ACTION_ID

    override fun getHelpId(): String? = null
}
