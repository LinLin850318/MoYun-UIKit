# 变更记录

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
