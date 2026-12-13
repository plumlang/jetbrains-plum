package com.elixpo.plumlang

import com.intellij.execution.configurations.GeneralCommandLine
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.SystemInfo
import com.intellij.util.EnvironmentUtil
import com.redhat.devtools.lsp4ij.LanguageServerFactory
import com.redhat.devtools.lsp4ij.server.OSProcessStreamConnectionProvider
import com.redhat.devtools.lsp4ij.server.StreamConnectionProvider
import java.io.File

/** Starts `plum lsp`, the Plumlang language server, over stdio. */
class PlumLanguageServerFactory : LanguageServerFactory {
    override fun createConnectionProvider(project: Project): StreamConnectionProvider =
        PlumLanguageServer(project)
}

class PlumLanguageServer(project: Project) : OSProcessStreamConnectionProvider() {
    init {
        val commandLine = GeneralCommandLine(findPlum(), "lsp")
            .withParentEnvironmentType(GeneralCommandLine.ParentEnvironmentType.CONSOLE)
        project.basePath?.let { commandLine.withWorkDirectory(it) }
        setCommandLine(commandLine)
    }
}

/**
 * The `plum` binary: `$PLUM_PATH` if set, else `plum` on the `PATH`, else
 * where the installer puts it; plain `plum` if none is found, so that the
 * error names it.
 */
internal fun findPlum(): String {
    System.getenv("PLUM_PATH")?.takeIf { it.isNotBlank() && File(it).canExecute() }?.let { return it }
    val exe = if (SystemInfo.isWindows) "plum.exe" else "plum"
    // The PATH of the user's shell: on macOS an IDE started from the Dock
    // does not inherit it.
    EnvironmentUtil.getValue("PATH")
        ?.split(File.pathSeparatorChar)
        ?.filter { it.isNotBlank() }
        ?.map { File(it, exe) }
        ?.firstOrNull { it.isFile && it.canExecute() }
        ?.let { return it.absolutePath }
    val home = System.getProperty("user.home")
    val candidates = if (SystemInfo.isWindows) {
        listOfNotNull(System.getenv("LOCALAPPDATA")?.let { "$it\\Plumlang\\bin\\$exe" })
    } else {
        listOf("$home/.plum/bin/$exe", "/opt/homebrew/bin/$exe", "/usr/local/bin/$exe")
    }
    candidates
        .map(::File)
        .firstOrNull { it.canExecute() }
        ?.let { return it.absolutePath }
    return exe
}
