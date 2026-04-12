package com.github.imsuperlative.intellijpesttyped.profile

import com.github.imsuperlative.intellijpesttyped.PestTypedBundle
import com.intellij.execution.ExecutionException
import com.intellij.execution.configurations.RunProfile
import com.intellij.execution.configurations.RunProfileState
import com.intellij.execution.configurations.RunnerSettings
import com.intellij.execution.runners.ExecutionEnvironment
import com.intellij.execution.runners.GenericProgramRunner
import com.intellij.execution.runners.RunContentBuilder
import com.intellij.execution.ui.RunContentDescriptor
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.jetbrains.php.PhpBundle
import com.jetbrains.php.config.commandLine.PhpCommandSettingsBuilder
import com.pestphp.pest.configuration.PestRunConfiguration

class PestProfileProgramRunner : GenericProgramRunner<RunnerSettings>() {
    companion object {
        const val RUNNER_ID: String = "PestProfileRunner"
    }

    override fun canRun(
        executorId: String,
        profile: RunProfile,
    ): Boolean = executorId == PestProfileTestExecutor.EXECUTOR_ID && profile is PestRunConfiguration

    @Suppress("ThrowsCount")
    override fun doExecute(
        state: RunProfileState,
        environment: ExecutionEnvironment,
    ): RunContentDescriptor? {
        val runConfiguration =
            environment.runProfile as? PestRunConfiguration
                ?: throw ExecutionException(PestTypedBundle.message("executor.profile.not.supported"))

        FileDocumentManager.getInstance().saveAllDocuments()

        val interpreter =
            runConfiguration.interpreter
                ?: throw ExecutionException(PhpCommandSettingsBuilder.getInterpreterNotFoundError())

        val command =
            runConfiguration.createCommand(
                interpreter,
                mutableMapOf(),
                mutableListOf(),
                false,
            )
        command.addEnv("SPX_ENABLED", "1")

        val executionResult =
            runConfiguration
                .checkAndGetState(environment, command)
                ?.execute(environment.executor, this)
                ?: throw ExecutionException(PhpBundle.message("execution.result.is.null"))

        return RunContentBuilder(executionResult, environment).showRunContent(environment.contentToReuse)
    }

    override fun getRunnerId(): String = RUNNER_ID
}
