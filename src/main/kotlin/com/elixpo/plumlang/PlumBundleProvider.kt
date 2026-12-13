package com.elixpo.plumlang

import com.intellij.openapi.application.PathManager
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider.PluginBundle
import java.nio.file.Files
import java.nio.file.Path

/** Gives the TextMate plugin the Plumlang grammar shipped in `<plugin>/textmate/plum`. */
class PlumBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<PluginBundle> {
        // This class is in <plugin>/lib/<jar>; the bundle is beside lib/.
        val jar = PathManager.getJarPathForClass(PlumBundleProvider::class.java) ?: return emptyList()
        val bundle = Path.of(jar).parent?.parent?.resolve("textmate")?.resolve("plum") ?: return emptyList()
        return if (Files.isDirectory(bundle)) listOf(PluginBundle("Plumlang", bundle)) else emptyList()
    }
}
