# 变更记录

## 0.2.0

跟上游 COUI 对齐到 2.3.0，并把工具箱里那套按钮动效正式收进库里：

- 依赖升到 `io.github.suqi8.coui.kmp:coui-ui:2.3.0`（2.1 → 2.3 无破坏性改动）。
- 新增 `Modifier.moTap`：按下 70ms 内把高光吸到手指位置并轻微内缩，松手用弹簧回弹（过冲一点点再停）；
  没有底色的行不缩放，改为按下一层淡色 veil。
- 新增 `MoGlowButton` / `rememberMoGlowPhase`：浅色底 + 强调色字 + 跟手柔光的胶囊按钮。
- `MoMotion` 增加 `press` / `settle` / `enter` 三个弹簧口径，曲线直接取 COUI 2.3 的
  `couiSpring(response, bounce)`（ColorOS folme 手感），不再本地手调 dampingRatio/stiffness。
- `MoPrimaryButton`、`MoSecondaryButton`、`MoMiniChip`、`MoClickableRow`、`MoPreferenceRow`、
  `MoDeviceCard`、`MoSheet` 的行按钮统一换成 `moTap`。
- 功能切换胶囊（自带滑动指示器那一族）不套用，避免两层跟手光打架。

## 0.1.0

首个对外开放版本，从工具箱的 COUI 界面层抽出来：

- `MoTheme`：基于 COUI 的浅/深色主题入口，可传种子色。
- `MoMotion` + `Modifier.moEnter`：260ms 强调减速进场，逐项 24ms 错峰。
- 基础组件：`MoCard`、`MoCardBlock`、`MoSectionTitle`、`MoDivider`、`MoHint`、`MoEmpty`、`MoDot`。
- 胶囊与按钮：`MoFilterPill`、`MoFilterRail`、`MoMiniChip`、`MoStatusChip`、`MoPrimaryButton`、`MoSecondaryButton`。
- 行组件：`MoSwitchRow`、`MoPreferenceRow`、`MoClickableRow`。
- 容器：`MoLazyPage`。
- 弹层：`MoSheet`（统一确认/说明弹窗）、`MoChoiceSheet`（单选）。
- 产品展示：`MoTiltedImage`、`MoDeviceCard`（倾斜机身、右侧出图）。
- `MoShowcasePage`：一页看完全部组件。
