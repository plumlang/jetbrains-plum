# Plumlang for JetBrains IDEs

A plugin for IntelliJ IDEA, PyCharm, WebStorm, GoLand, CLion, Rider,
RustRover and the other IntelliJ-based IDEs (2025.3 and
later) that adds [Plumlang](https://plum.elixpo.com):

- **Highlighting** of `.plum` files, comment toggling (`Ctrl+/` for `#`,
  `Ctrl+Shift+/` for `#[ ... ]#`), bracket matching and auto-closing,
  from the Plumlang TextMate grammar (the same one the VS Code extension
  uses).
- **The language server**, `plum lsp`: errors as you type, quick
  documentation, go to declaration, find usages, rename, code
  completion, reformat code (`plum fmt`) and semantic highlighting.

## Install

1. Install the `plum` binary; see [plum.elixpo.com](https://plum.elixpo.com).
2. In the IDE: **Settings > Plugins > Marketplace**, search for
   **Plumlang**, **Install**. The IDE installs
   [LSP4IJ](https://plugins.jetbrains.com/plugin/23257-lsp4ij) with it.

Or download the zip from the
[latest build](https://github.com/plumlang/jetbrains-plum/actions/workflows/build.yml)
(artifact `plumlang-plugin`) and use **Settings > Plugins > ⚙ > Install
Plugin from Disk...**; install LSP4IJ from the Marketplace first.

The plugin finds `plum` in `$PLUM_PATH`, then on the `PATH`, then where
the installer puts it (`~/.plum/bin`, or `%LOCALAPPDATA%\Plumlang\bin` on
Windows). The server's state and log are in the **Language Servers** tool
window (from LSP4IJ).

## Why LSP4IJ

JetBrains' own LSP API is available only in the commercial IDEs (and in
unified PyCharm), not in the IntelliJ IDEA open source builds or Android
Studio. LSP4IJ is a free, open source (EPL-2.0) LSP client by Red Hat
that runs in every IntelliJ-based IDE, so the plugin works for everyone,
whichever IDE or licence they use. LSP4IJ also gives the server a console
and trace log in its **Language Servers** tool window. The plugin
supports 2025.3 and later because LSP4IJ supports the IntelliJ releases
of the last year.

Highlighting comes from the TextMate grammar rather than a Plumlang
lexer and parser written for the IntelliJ platform; the language server
adds semantic highlighting on top of it.

## Build

```
./gradlew buildPlugin     # build/distributions/jetbrains-plum-1.0.0.zip
./gradlew verifyPlugin    # IntelliJ Plugin Verifier against the recommended IDEs
./gradlew runIde          # an IDE with the plugin installed
```

It needs JDK 21. The first build downloads an IntelliJ IDEA (about
1.5 GB). GitHub Actions builds the zip and runs the verifier on every
push ([build.yml](.github/workflows/build.yml)); the zip is the
`plumlang-plugin` artifact of the run.

The grammar in `textmate/plum/` is a copy of `vscode/syntaxes/` and
`vscode/language-configuration.json` from
[plumlang/branding](https://github.com/plumlang/branding); update it
there first. It ships in the plugin's directory (`<plugin>/textmate/plum`),
because the TextMate plugin reads bundles from a folder on disk.

## Publish to JetBrains Marketplace

Uploading is done by hand, from a JetBrains account.

1. Download the zip: on the
   [Actions page](https://github.com/plumlang/jetbrains-plum/actions/workflows/build.yml),
   open the run for the `1.0.0` tag and download the `plumlang-plugin`
   artifact (it is a zip holding `jetbrains-plum-1.0.0.zip`; upload the
   inner zip). Check that the `verify` job of the same run passed.
2. Sign in at [plugins.jetbrains.com](https://plugins.jetbrains.com) and
   choose **Upload plugin** from the account menu.
3. The first time: accept the JetBrains Marketplace Developer Agreement
   and create the **Elixpo** vendor profile (the vendor named in
   `plugin.xml`), and use it as the vendor.
4. Fill in the form:
   - **Plugin file**: `jetbrains-plum-1.0.0.zip`.
   - **License**: Apache-2.0, with the source link
     `https://github.com/plumlang/jetbrains-plum` (an open source licence
     needs a source link).
   - **Tags**: at least one, e.g. *Languages*, *Programming Language*,
     *LSP*.
   - Leave **Hidden** unchecked unless the plugin should stay unlisted
     after approval.
5. Submit. JetBrains reviews new plugins by hand (usually a few working
   days). Name, description, vendor and change notes come from
   `plugin.xml`, and the icon from `META-INF/pluginIcon.svg`.
6. After approval, add a screenshot (at least 1200 x 760, no desktop
   background) of a `.plum` file on the plugin page.

Later versions: bump `pluginVersion` in `gradle.properties` and the
`change-notes` in `plugin.xml`, tag, and upload the new zip on the
plugin's page (**Upload Update**). Publishing can be automated later
with `./gradlew publishPlugin` and a Marketplace token.

## License

Apache-2.0; see [LICENSE](LICENSE) and [NOTICE](NOTICE), which reserves
the Plumlang name and marks.
