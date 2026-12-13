package com.elixpo.plumlang

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.extensions.PluginId
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider.PluginBundle
import java.nio.file.Files

/** Gives the TextMate plugin the Plumlang grammar shipped in `<plugin>/textmate/plum`. */
class PlumBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<PluginBundle> {
        val plugin = PluginManagerCore.getPlugin(PluginId.getId(PLUGIN_ID)) ?: return emptyList()
        val bundle = plugin.pluginPath.resolve("textmate").resolve("plum")
        return if (Files.isDirectory(bundle)) listOf(PluginBundle("Plumlang", bundle)) else emptyList()
    }

    companion object {
        const val PLUGIN_ID = "com.elixpo.plumlang"
    }
}
