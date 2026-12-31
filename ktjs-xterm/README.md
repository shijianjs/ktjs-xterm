# ktjs-xterm

Kotlin/JS wrapper for [`@xterm/xterm`](https://www.npmjs.com/package/@xterm/xterm) 6.0.0 and five of
the addons published alongside it (`fit`, `search`, `serialize`, `unicode11`, `web-links`).

## Installation

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-xterm:6.0.0-kt.1")
}
```

## Usage

```kotlin
import io.github.shijianjs.ktjs.xterm.Xterm
import io.github.shijianjs.ktjs.xterm.listen
import io.github.shijianjs.ktjs.xterm.options
import io.github.shijianjs.ktjs.xterm.terminalTheme

val terminal = Xterm.create(
    options {
        cols = 80
        rows = 24
        fontSize = 14.0
        convertEol = true
        theme = terminalTheme { background = "#0d1117"; foreground = "#e6edf3" }
    },
)
terminal.open(host) // a sized HTMLElement
terminal.write("\u001b[32mready\u001b[0m\r\n")
terminal.onData.listen { data -> terminal.write(data.replace("\r\n", "\n").replace("\r", "\n")) }
```

Events are function types with a `listen` extension that returns an `IDisposable`; the options
object is built with `options { … }`, and addons (`addon.FitAddon`, `addon.SearchAddon`,
`addon.SerializeAddon`, `addon.Unicode11Addon`, `addon.WebLinksAddon`) load through `loadAddon`.

## Build and test

```bash
./gradlew :ktjs-xterm:jsBrowserTest
```

After adding or upgrading an npm dependency, refresh the shared lock file:

```bash
./gradlew kotlinUpgradePackageLock
```
