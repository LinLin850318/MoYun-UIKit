package io.github.moyun.uikit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * 组件总览页：一次性把库里的主要组件摆出来，接进来先看这一页就能确认视觉是否一致。
 * 外部工程可以直接把它放进一个临时 Activity 里验收，验收完删掉即可。
 */
@Composable
fun MoShowcasePage(art: androidx.compose.ui.graphics.ImageBitmap? = null) {
    var tab by remember { mutableIntStateOf(0) }
    var switchOn by remember { mutableStateOf(true) }
    var sheet by remember { mutableStateOf(false) }
    var choice by remember { mutableStateOf(false) }

    MoLazyPage {
        item("hero") {
            MoDeviceCard(
                title = "MoYun UIKit",
                chip = "示例",
                subtitle = "ColorOS 材质 · 倾斜产品图 · 统一动效",
                actionText = "查看全部组件",
                onAction = { sheet = true },
                onClick = { sheet = true },
                art = art,
                modifier = Modifier.moPagePadding(),
            )
        }
        item("rail") {
            MoFilterRail(
                labels = listOf("全部", "本机", "已订阅", "历史"),
                selected = tab,
                onSelect = { tab = it },
            )
        }
        item("card") {
            MoCardBlock(
                title = "内容卡片",
                summary = "16dp 页边、18dp 圆角、卡片内 16/14dp 内边距",
                modifier = Modifier.moPagePadding(),
            ) {
                Text("正文用 COUI 的 bodyM / bodyXS 字阶，颜色只用 labelPrimary 与 labelSecondary。", style = COUITheme.textStyles.bodyS, color = COUITheme.colorScheme.labelPrimary)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MoMiniChip("下载", onClick = {})
                    MoMiniChip("复制", onClick = {})
                    MoStatusChip("可用", Color(0xFF12A05C))
                    MoStatusChip("限流", Color(0xFFE0453A))
                }
            }
        }
        item("switch") {
            MoCard(Modifier.moPagePadding()) {
                MoSwitchRow(
                    title = "更新提醒",
                    summary = "订阅机型有新版本时在通知栏提醒",
                    checked = switchOn,
                    onCheckedChange = { switchOn = it },
                    modifier = Modifier.padding(horizontal = 0.dp),
                )
                MoDivider()
                MoPreferenceRow(title = "下载线程", summary = "自动按包体积分档", onClick = { choice = true })
            }
        }
        item("buttons") {
            MoCard(Modifier.moPagePadding()) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MoPrimaryButton("主按钮", { sheet = true }, Modifier.weight(1f))
                    MoSecondaryButton("次按钮", { choice = true }, Modifier.weight(1f))
                }
            }
        }
        item("tips") {
            Box(Modifier.moPagePadding()) {
                Column {
                    MoHint("说明块：一段浅底提示，用于解释口径而不是报警。")
                    Spacer(Modifier.height(8.dp))
                    MoEmpty("还没有内容", "这里会显示列表为空时的样子")
                }
            }
        }
        item("section") { MoSectionTitle("小节标题") }
    }

    MoSheet(
        visible = sheet,
        title = "统一弹层",
        primaryLabel = "知道了",
        onPrimary = { sheet = false },
        onDismiss = { sheet = false },
        secondaryLabel = "取消",
        onSecondary = { sheet = false },
    ) {
        Text("所有确认、说明、协议都用这一个弹层：大圆角、居中标题、可滚动正文、底部胶囊按钮，没有拖柄和分隔线。", style = COUITheme.textStyles.bodyS, color = COUITheme.colorScheme.labelPrimary)
    }

    MoChoiceSheet(
        visible = choice,
        title = "下载线程",
        options = listOf("自动分配", "4 线程", "8 线程", "16 线程"),
        selected = 0,
        onConfirm = { choice = false },
        onDismiss = { choice = false },
        descTitle = "多线程下载",
        descLines = listOf("自动模式按包体积分档，再用设备核数封顶。", "官方 CDN 不支持分段时自动退回单连接。"),
    )
}
