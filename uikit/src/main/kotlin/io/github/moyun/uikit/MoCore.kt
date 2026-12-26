package io.github.moyun.uikit

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import io.github.suqi8.coui.kmp.basic.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.Card
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

/** 全库统一的尺寸落脚点：新页面直接引用，不要每页各写一套 16/18/24dp。 */
object MoMetrics {
    val pageH: Dp = 16.dp
    val cardRadius: Dp = 18.dp
    val cardPadH: Dp = 16.dp
    val cardPadV: Dp = 14.dp
    val blockGap: Dp = 12.dp
    val rowGap: Dp = 8.dp
    val accent: Color = Color(0xFF0A7BFF)
}

/** 普通内容卡片：16dp 页边、16/14dp 内边距、18dp 圆角。 */
@Composable
fun MoCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier,
        insideMargin = PaddingValues(horizontal = MoMetrics.cardPadH, vertical = MoMetrics.cardPadV),
        content = content,
    )
}

/** 带标题的卡片：标题在卡内第一行，正文跟在下面。 */
@Composable
fun MoCardBlock(
    title: String,
    modifier: Modifier = Modifier,
    summary: String = "",
    content: @Composable ColumnScope.() -> Unit,
) {
    MoCard(modifier.fillMaxWidth()) {
        Text(
            title,
            style = COUITheme.textStyles.bodyM,
            color = COUITheme.colorScheme.labelPrimary,
            fontWeight = FontWeight.SemiBold,
        )
        if (summary.isNotBlank()) {
            Spacer(Modifier.height(3.dp))
            Text(summary, style = COUITheme.textStyles.bodyXS, color = COUITheme.colorScheme.labelSecondary)
        }
        Spacer(Modifier.height(10.dp))
        content()
    }
}

/** 分组标题：页内小节用，左侧留出页边距。 */
@Composable
fun MoSectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        style = COUITheme.textStyles.bodyXS,
        color = COUITheme.colorScheme.labelSecondary,
        modifier = modifier.padding(start = MoMetrics.pageH, end = MoMetrics.pageH, top = 14.dp, bottom = 6.dp),
    )
}

/** 分隔线：卡片内两条内容之间才用，弹窗里不要。 */
@Composable
fun MoDivider(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(COUITheme.colorScheme.divider.copy(alpha = 0.6f)),
    )
}

/** 说明块：一段浅底 + 两行以内的提示文字。 */
@Composable
fun MoHint(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(COUITheme.colorScheme.labelPrimary.copy(alpha = 0.05f))
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        Text(text, style = COUITheme.textStyles.bodyXS, color = COUITheme.colorScheme.labelSecondary)
    }
}

/** 空态：一行标题 + 一行说明，居中。 */
@Composable
fun MoEmpty(title: String, hint: String, modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = COUITheme.textStyles.bodyM, color = COUITheme.colorScheme.labelPrimary)
        if (hint.isNotBlank()) {
            Spacer(Modifier.height(6.dp))
            Text(hint, style = COUITheme.textStyles.bodyXS, color = COUITheme.colorScheme.labelSecondary)
        }
    }
}

/** 状态小胶囊：绿/红/蓝都走调用方传入的颜色。 */
@Composable
fun MoStatusChip(text: String, color: Color, modifier: Modifier = Modifier) {
    Text(
        text,
        style = COUITheme.textStyles.bodyXS,
        color = color,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.14f))
            .padding(horizontal = 9.dp, vertical = 3.dp),
    )
}

/** 可点的小胶囊（行内动作，例如「下载」「重试」）。 */
@Composable
fun MoMiniChip(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Text(
        label,
        style = COUITheme.textStyles.bodyXS,
        color = COUITheme.colorScheme.primary,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(COUITheme.colorScheme.labelPrimary.copy(alpha = 0.06f))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 7.dp),
    )
}

/** 主按钮：实心蓝底胶囊，整行宽或按权重分配。 */
@Composable
fun MoPrimaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val alpha by animateFloatAsState(if (enabled) 1f else 0.45f, tween(160), label = "moPrimaryAlpha")
    Box(
        modifier
            .clip(RoundedCornerShape(50))
            .background(MoMetrics.accent.copy(alpha = alpha))
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 18.dp, vertical = 11.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, style = COUITheme.textStyles.bodyS, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

/** 次要按钮：浅底胶囊，与主按钮同高。 */
@Composable
fun MoSecondaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Box(
        modifier
            .clip(RoundedCornerShape(50))
            .background(COUITheme.colorScheme.labelPrimary.copy(alpha = if (enabled) 0.06f else 0.03f))
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 18.dp, vertical = 11.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            style = COUITheme.textStyles.bodyS,
            color = if (enabled) COUITheme.colorScheme.labelPrimary else COUITheme.colorScheme.labelSecondary,
        )
    }
}

/** 筛选胶囊：选中态只过渡底色与字色，尺寸不变，行内切换不会推挤相邻项。 */
@Composable
fun MoFilterPill(
    selected: Boolean,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dark = COUITheme.colorScheme.isDark
    val container by animateColorAsState(
        targetValue = when {
            selected && dark -> Color(0xFF2B2D32)
            selected -> Color.White
            dark -> Color(0xFF23252A)
            else -> Color(0xFFEFEFF0)
        },
        animationSpec = tween(220, easing = FastOutSlowInEasing),
        label = "moPillBg",
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) COUITheme.colorScheme.labelPrimary else COUITheme.colorScheme.labelPrimary.copy(alpha = 0.66f),
        animationSpec = tween(220),
        label = "moPillText",
    )
    val outline = if (selected) {
        if (dark) Color.White.copy(alpha = 0.10f) else Color.Black.copy(alpha = 0.05f)
    } else Color.Transparent
    Text(
        label,
        style = COUITheme.textStyles.bodyS,
        color = textColor,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        maxLines = 1,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(container)
            .border(1.dp, outline, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 9.dp),
    )
}

/** 一行筛选胶囊，选中项自动滚进可见区。 */
@Composable
fun MoFilterRail(
    labels: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    edge: Dp = MoMetrics.pageH,
) {
    val state = rememberLazyListState()
    LaunchedEffect(selected) {
        if (selected in labels.indices) {
            runCatching { state.animateScrollToItem((selected - 1).coerceAtLeast(0)) }
        }
    }
    androidx.compose.foundation.lazy.LazyRow(
        state = state,
        contentPadding = PaddingValues(horizontal = edge),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(labels.size) { i ->
            MoFilterPill(selected = i == selected, label = labels[i], onClick = { onSelect(i) })
        }
    }
}

/** 开关行：标题 + 两行说明 + 右侧开关，开关用系统蓝，不用主题紫。 */
@Composable
fun MoSwitchRow(
    title: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailing: (@Composable RowScope.() -> Unit)? = null,
) {
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = COUITheme.textStyles.bodyM, color = COUITheme.colorScheme.labelPrimary)
            if (summary.isNotBlank()) {
                Spacer(Modifier.height(3.dp))
                Text(
                    summary,
                    style = COUITheme.textStyles.bodyXS,
                    color = COUITheme.colorScheme.labelSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        trailing?.invoke(this)
        Spacer(Modifier.width(10.dp))
        Switch(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
    }
}

/** 可点的设置行：标题 + 说明 + 右侧箭头。 */
@Composable
fun MoPreferenceRow(
    title: String,
    summary: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leading: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .heightIn(min = 60.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) {
            leading()
            Spacer(Modifier.width(12.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, style = COUITheme.textStyles.bodyM, color = COUITheme.colorScheme.labelPrimary)
            if (summary.isNotBlank()) {
                Spacer(Modifier.height(3.dp))
                Text(summary, style = COUITheme.textStyles.bodyXS, color = COUITheme.colorScheme.labelSecondary, maxLines = 2)
            }
        }
        Text("›", style = COUITheme.textStyles.bodyM, color = COUITheme.colorScheme.labelTertiary)
    }
}

/** 页面容器：统一页边、底栏安全区与滚动手感；内容用 [LazyColumn] 的 DSL 写。 */
@Composable
fun MoLazyPage(
    modifier: Modifier = Modifier,
    topPadding: Dp = 8.dp,
    bottomPadding: Dp = 24.dp,
    content: LazyListScope.() -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(top = topPadding, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(MoMetrics.blockGap),
        content = content,
    )
}

/** 让一行内容左右各留一个页边距，省得每个 item 都写 padding。 */
fun Modifier.moPagePadding(): Modifier = this.padding(horizontal = MoMetrics.pageH)

/** 圆点：列表项前面那颗状态点。 */
@Composable
fun MoDot(color: Color, size: Dp = 8.dp, modifier: Modifier = Modifier) {
    Box(
        modifier
            .size(size)
            .clip(RoundedCornerShape(50))
            .background(color),
    )
}

/** 缩略一层：给卡片内的小按钮留出可点热区的通用容器。 */
@Composable
fun MoClickableRow(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier
            .fillMaxWidth()
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}
