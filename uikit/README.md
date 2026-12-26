<div align="center">

# MoYun UIKit

从「My Tools」工具箱里抽出来的那套 Compose 界面：卡片、胶囊、弹层、倾斜产品图与统一进场动效。

[![minSdk 26](https://img.shields.io/badge/minSdk-26-3DDC84)](https://developer.android.com)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.12-4285F4)](https://developer.android.com/jetpack/compose)
[![License MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)

</div>

这套界面按 ColorOS 17 的材质与圆角口径做，底层用的是 COUI（`io.github.suqi8.coui.kmp:coui-ui`，Apache-2.0）。
库只做**版式与组合**：颜色、字阶、卡片材质都来自 COUI，所以接入方如果已经在用 COUI，观感是一致的；
如果宿主用的是 Material 3，也不冲突——`MoTheme` 只负责把 COUI 主题套在内容外面，不接管 Scaffold 与导航。

## 特点

- **口径集中**：页边 16dp、卡片圆角 18dp、卡片内边距 16/14dp、进场 260ms，都只有一处定义（`MoMetrics` / `MoMotion`）。
- **组件组合而不是重造**：开关、卡片、文字沿用 COUI 的实现，库只补上层排版与交互细节。
- **产品展示三件套**：`MoTiltedImage` / `MoDeviceCard` / `MoShowcasePage`，直接把倾斜机身卡搬到别的应用里。
- **无业务耦合**：不读 SharedPreferences、不请求网络、不依赖任何工具箱类；数据都从参数进来。
- **一眼验收**：`MoShowcasePage()` 把全部组件摆在一页，接进来先看它。

## 接入

### 方式一：JitPack

在 `settings.gradle.kts` 里加仓库：

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

在模块里加依赖（版本用下面标签，换新版本只改 tag）：

```kotlin
dependencies {
    implementation("com.github.LinLin850318.MoYun-UIKit:uikit:v0.1.0")
}
```

宿主模块需要已启用 Compose：

```kotlin
android { buildFeatures { compose = true } }
```

### 方式二：本地 AAR

```bash
./gradlew :uikit:assembleRelease
# 产物：uikit/build/outputs/aar/uikit-release.aar
```

把 AAR 放进 `libs/`，再 `implementation(files("libs/uikit-release.aar"))`，同时自行引入
`androidx.compose.ui` / `foundation` 与 `io.github.suqi8.coui.kmp:coui-ui:2.1.0`。

## 快速开始

```kotlin
class DemoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoTheme {                       // 跟随系统深浅色；MoTheme(dark = true) 可强制
                MoShowcasePage()            // 组件总览，验收完可以删掉
            }
        }
    }
}
```

### 一张内容页

```kotlin
MoLazyPage {
    item("device") {
        MoDeviceCard(
            title = "OPPO Reno14",
            chip = "本机",
            subtitle = "PLA110 · Android 17",
            actionText = "查看版本",
            onAction = { /* 跳详情 */ },
            art = myBitmap,                 // 透明底产品图，ImageBitmap
            modifier = Modifier.moPagePadding(),
        )
    }
    item("card") {
        MoCardBlock("下载设置", summary = "官方 CDN 支持分段时并行拉取", modifier = Modifier.moPagePadding()) {
            MoSwitchRow("只走 Wi-Fi", "移动网络下暂停下载", checked = wifiOnly, onCheckedChange = { wifiOnly = it })
            MoDivider()
            MoPreferenceRow("下载线程", "自动按包体积分档", onClick = { showThreads = true })
        }
    }
}
```

### 弹层

```kotlin
MoSheet(
    visible = confirm,
    title = "更新对比",
    primaryLabel = "关闭",
    onPrimary = { confirm = false },
    onDismiss = { confirm = false },
    secondaryLabel = "复制",
    onSecondary = { copy() },
) {
    Text("本机 PLA110_17.0.0.101，官方通道暂未返回更新的整包。", style = COUITheme.textStyles.bodyS)
}
```

## 组件清单

| 分类 | 组件 | 说明 |
| --- | --- | --- |
| 主题 | `MoTheme` | COUI 主题入口，`dark` / `keyColor` 两个参数 |
| 动效 | `MoMotion`、`Modifier.moEnter` | 260ms 强调减速；`stagger(index)` 逐项错峰 |
| 容器 | `MoLazyPage`、`Modifier.moPagePadding()` | 统一页边、底部留白、卡片间距 12dp |
| 卡片 | `MoCard`、`MoCardBlock` | 18dp 圆角、16/14dp 内边距 |
| 文本块 | `MoSectionTitle`、`MoHint`、`MoEmpty`、`MoDivider` | 小节标题、说明块、空态、卡内分隔线 |
| 胶囊 | `MoFilterPill`、`MoFilterRail`、`MoMiniChip`、`MoStatusChip` | 选中只过渡底色，尺寸不变 |
| 按钮 | `MoPrimaryButton`、`MoSecondaryButton` | 蓝底主按钮 / 浅底次按钮，同高 |
| 行 | `MoSwitchRow`、`MoPreferenceRow`、`MoClickableRow` | 设置页常用三种行 |
| 弹层 | `MoSheet`、`MoChoiceSheet` | 统一确认弹窗 / 单选弹窗 |
| 产品图 | `MoTiltedImage`、`MoDeviceCard` | 左倾 8° + 9° 透视 + 1.08 倍，右侧出图 104dp |
| 验收 | `MoShowcasePage` | 全部组件在一页 |

## 设计口径

| 项 | 值 |
| --- | --- |
| 页边距 | 16dp（`MoMetrics.pageH`） |
| 卡片圆角 / 内边距 | 18dp / 16dp·14dp |
| 卡片间距 | 12dp |
| 主色 | `#0A7BFF`（只用按钮、链接、选中态） |
| 进场 | 260ms，`cubic-bezier(0.33, 0, 0, 1)`，位移 16dp、缩放 0.97→1 |
| 退场 | 200ms |
| 机身图 | 旋转 -8°、透视 9°、`cameraDistance = 14 × density`、放大 1.08 |
| 遮罩与阴影 | 不使用大面积投影，深色下靠 `labelPrimary` 4%~6% 透明层分层 |

> 图片请用透明底 PNG/WebP：白底图在深色卡片上会露出一块白。

## 兼容性

- 最低 Android 8.0（API 26），编译 SDK 38；
- 依赖 `androidx.compose:compose-bom:2026.12.00` 与 `io.github.suqi8.coui.kmp:coui-ui:2.1.0`；
- 不依赖 `material3`，宿主的 Material 主题不会被覆盖；
- 库本身不申请任何权限、不启动任何组件（空 `AndroidManifest`）。

## 授权

`uikit/` 目录单独以 MIT 授权，可自由用于商业项目；仓库其余部分仍按根目录 `NOTICE.md` 的条款使用。
