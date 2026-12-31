# ktjs-xterm

[`@xterm/xterm`](https://www.npmjs.com/package/@xterm/xterm) 6.0.0 以及随上游发布的五个 addon
（`fit`、`search`、`serialize`、`unicode11`、`web-links`）的 Kotlin/JS 封装。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-xterm:6.0.0-kt.1")
}
```

## 用法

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
terminal.open(host) // 一个已有尺寸的 HTMLElement
terminal.write("\u001b[32mready\u001b[0m\r\n")
terminal.onData.listen { data -> terminal.write(data.replace("\r\n", "\n").replace("\r", "\n")) }
```

事件是函数类型，`listen` 扩展返回 `IDisposable`；选项对象用 `options { … }` 构造，addon（`addon.FitAddon`、
`addon.SearchAddon`、`addon.SerializeAddon`、`addon.Unicode11Addon`、`addon.WebLinksAddon`）通过
`loadAddon` 装载。

## 构建与测试

```bash
./gradlew :ktjs-xterm:jsBrowserTest
```

新增或升级 npm 依赖后，刷新共享锁文件：

```bash
./gradlew kotlinUpgradePackageLock
```
