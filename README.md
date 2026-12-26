<div align="center">

# MoYun UIKit

一套按 ColorOS 17 口径写的 Jetpack Compose 界面组件库：卡片、胶囊、弹层、倾斜产品图、统一进场动效。

[![minSdk 26](https://img.shields.io/badge/minSdk-26-3DDC84)](https://developer.android.com)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.12-4285F4)](https://developer.android.com/jetpack/compose)
[![License MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)

</div>

这个仓库只放界面库本体，不带任何业务代码：不读 SharedPreferences、不请求网络、不认识任何型号或厂商。
调用方把数据当参数传进来，库负责版式、材质和动效。

## 一分钟接入

`settings.gradle.kts`：

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

模块依赖：

```kotlin
dependencies {
    implementation("com.github.LinLin850318.MoYun-UIKit:uikit:v0.1.0")
}
```

宿主模块打开 Compose 后直接用：

```kotlin
setContent {
    MoTheme {
        MoShowcasePage()   // 组件总览，先看一眼再动手
    }
}
```

## 口径

| 项 | 值 |
| --- | --- |
| 页边距 | 16dp |
| 卡片圆角 / 内边距 | 18dp / 16dp·14dp |
| 进场动效 | 260ms，`MoMotion.standard` |
| 最小系统 | Android 8.0（minSdk 26） |
| 主题来源 | COUI（`io.github.suqi8.coui.kmp:coui-ui`，Apache-2.0） |

颜色、字阶、卡片材质都来自 COUI；本库不引入 Material 3，宿主用 Material 3 也不冲突。

## 组件

`MoTheme`、`MoMotion` + `Modifier.moEnter`、`MoCard` / `MoCardBlock` / `MoSectionTitle` / `MoDivider` /
`MoHint` / `MoEmpty` / `MoDot` / `MoClickableRow`、`MoFilterPill` / `MoFilterRail` / `MoMiniChip` /
`MoStatusChip` / `MoPrimaryButton` / `MoSecondaryButton`、`MoSwitchRow` / `MoPreferenceRow`、
`MoLazyPage` / `Modifier.moPagePadding()`、`MoSheet` / `MoChoiceSheet`、
`MoTiltedImage` / `MoDeviceCard`、`MoShowcasePage`。

完整参数与示例见 [uikit/README.md](uikit/README.md)，版本变化见 [uikit/CHANGELOG.md](uikit/CHANGELOG.md)。

## 本地构建

```bash
./gradlew :uikit:assembleRelease
# 产物：uikit/build/outputs/aar/uikit-release.aar
```

## 许可

MIT，见 [LICENSE](LICENSE)。COUI 依其 Apache-2.0 许可使用。