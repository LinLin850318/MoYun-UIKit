package io.github.moyun.uikit

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * 统一弹层：悬浮大圆角面板、居中标题、可滚动正文、底部胶囊按钮。
 *
 * 全库只有这一种弹窗长相，确认、说明、选择都走它；不带拖柄、不带分隔线。
 */
@Composable
fun MoSheet(
    visible: Boolean,
    title: String,
    primaryLabel: String,
    onPrimary: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    secondaryLabel: String? = null,
    onSecondary: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!visible) return
    val tone = COUITheme.colorScheme
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = true),
    ) {
        val enter by animateFloatAsState(1f, tween(MoMotion.ENTER_MS), label = "moSheetIn")
        Column(
            modifier
                .padding(horizontal = 22.dp)
                .fillMaxWidth()
                .graphicsLayer {
                    alpha = enter
                    val s = 0.94f + 0.06f * enter
                    scaleX = s
                    scaleY = s
                }
                .clip(RoundedCornerShape(34.dp))
                .background(if (tone.isDark) Color(0xFF232426) else Color(0xFFF7F7F8))
                .padding(horizontal = 22.dp, vertical = 24.dp),
        ) {
            Text(
                title,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = tone.labelPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(14.dp))
            Column(
                Modifier
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
            ) { content() }
            Spacer(Modifier.height(18.dp))
            if (secondaryLabel != null && onSecondary != null) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MoSecondaryButton(secondaryLabel, onSecondary, Modifier.weight(1f))
                    MoPrimaryButton(primaryLabel, onPrimary, Modifier.weight(1f))
                }
            } else {
                MoPrimaryButton(primaryLabel, onPrimary, Modifier.fillMaxWidth())
            }
        }
    }
}

/**
 * 单选弹层：给一组选项，确认时回传下标。用于系统/品牌/线程数这类「选一个」的场景。
 */
@Composable
fun MoChoiceSheet(
    visible: Boolean,
    title: String,
    options: List<String>,
    selected: Int,
    onConfirm: (Int) -> Unit,
    onDismiss: () -> Unit,
    descTitle: String = "",
    descLines: List<String> = emptyList(),
) {
    var picked by androidx.compose.runtime.remember(selected, options.size) {
        androidx.compose.runtime.mutableIntStateOf(selected.coerceIn(0, (options.size - 1).coerceAtLeast(0)))
    }
    if (!visible) return
    val tone = COUITheme.colorScheme
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(
            Modifier
                .padding(horizontal = 22.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(34.dp))
                .background(if (tone.isDark) Color(0xFF232426) else Color(0xFFF7F7F8))
                .padding(horizontal = 18.dp, vertical = 22.dp),
        ) {
            Text(
                title,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold,
                color = tone.labelPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            if (descTitle.isNotBlank() || descLines.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(tone.labelPrimary.copy(alpha = 0.04f))
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                ) {
                    if (descTitle.isNotBlank()) {
                        Text(descTitle, style = COUITheme.textStyles.bodyS, color = tone.labelPrimary)
                        Spacer(Modifier.height(4.dp))
                    }
                    descLines.forEach { line ->
                        Text(line, style = COUITheme.textStyles.bodyXS, color = tone.labelSecondary)
                        Spacer(Modifier.height(2.dp))
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Column(
                Modifier
                    .heightIn(max = 380.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                options.forEachIndexed { i, label ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (i == picked) MoMetrics.accent.copy(alpha = 0.12f) else Color.Transparent)
                            .moTap(onClick = { picked = i })
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            label,
                            style = COUITheme.textStyles.bodyS,
                            color = if (i == picked) MoMetrics.accent else tone.labelPrimary,
                            modifier = Modifier.weight(1f),
                        )
                        if (i == picked) {
                            Box(
                                Modifier
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(MoMetrics.accent),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text("✓", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MoSecondaryButton("取消", onDismiss, Modifier.weight(1f))
                MoPrimaryButton("确定", { onConfirm(picked) }, Modifier.weight(1f))
            }
        }
    }
}
