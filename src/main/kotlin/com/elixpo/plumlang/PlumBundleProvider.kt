package com.elixpo.plumlang

import com.intellij.ide.plugins.PluginManager
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider.PluginBundle
import java.nio.file.Files

/** Gives the TextMate plugin the Plumlang grammar shipped in `<plugin>/textmate/plum`. */
class PlumBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<PluginBundle> {
        val plugin = PluginManager.getPluginByClass(PlumBundleProvider::class.java) ?: return emptyList()
        val bundle = plugin.pluginPath.resolve("textmate").resolve("plum")
        return if (Files.isDirectory(bundle)) listOf(PluginBundle("Plumlang", bundle)) else emptyList()
    }
}
