<div align="center">

# MoYun UIKit

一套按 ColorOS 17 口径写的 Jetpack Compose 界面组件库：卡片、胶囊、弹层、倾斜产品图、统一进场动效，以及按压跟手 + 松手回弹的按钮动效。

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
    implementation("com.github.LinLin850318.MoYun-UIKit:uikit:v0.2.0")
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
| 按压动效 | 按下 70ms 跟手、松手 `MoMotion.press`（COUI `couiSpring`）回弹 |
| 最小系统 | Android 8.0（minSdk 26） |
| 主题来源 | COUI 2.3.0（`io.github.suqi8.coui.kmp:coui-ui`，Apache-2.0） |

颜色、字阶、卡片材质都来自 COUI；本库不引入 Material 3，宿主用 Material 3 也不冲突。

## 组件

`MoTheme`、`MoMotion` + `Modifier.moEnter`、`MoCard` / `MoCardBlock` / `MoSectionTitle` / `MoDivider` /
`MoHint` / `MoEmpty` / `MoDot` / `MoClickableRow`、`MoFilterPill` / `MoFilterRail` / `MoMiniChip` /
`MoStatusChip` / `MoPrimaryButton` / `MoSecondaryButton`、`MoSwitchRow` / `MoPreferenceRow`、
`MoLazyPage` / `Modifier.moPagePadding()`、`MoSheet` / `MoChoiceSheet`、
`MoTiltedImage` / `MoDeviceCard`、`MoShowcasePage`、`Modifier.moTap` /
`MoGlowButton` / `rememberMoGlowPhase`、`MoMotion.press|settle|enter`。

完整参数与示例见 [uikit/README.md](uikit/README.md)，版本变化见 [uikit/CHANGELOG.md](uikit/CHANGELOG.md)。

## 本地构建

```bash
./gradlew :uikit:assembleRelease
# 产物：uikit/build/outputs/aar/uikit-release.aar
```

## 许可

MIT，见 [LICENSE](LICENSE)。COUI 依其 Apache-2.0 许可使用。
## 机型产品图（assets/deviceart）

`uikit/src/main/assets/deviceart/*.webp` 是随库分发的机型产品图（OPPO / 一加 / 真我各系列代表图），
其它模块或 App 直接 `assets.open("deviceart/<名字>.webp")` 取，不用各自再塞一份。

取图顺序与档位约定（工具箱侧 `DeviceArt` 同一套规则）：

1. `deviceart/<档位>/<型号代码>.webp`（档位见下）
2. `deviceart/<型号代码>.webp`（平铺，仓库里的一机一图）
3. `deviceart/<系列代表图>.webp`（仅欧加真，其它品牌不给别家的图）

档位按发布年份：2024 及以后 `4k`、2022 及以后 `2k`、2018 及以后 `1k`、2016 及以后 `1080p`。
大图进内存前按档位限长边（4k→1440、2k→1280、1080p→1080、其余 1024），避免 4K 原图顶穿堆。
