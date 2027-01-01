package io.github.moyun.uikit

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Indication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * 按压动效：与工具箱（My Tools / 墨云）现在的按钮完全同一套。
 *
 * - 按下立刻跟手：光带吸到手指下面，控件轻微内缩（70ms 内到位，慢一点就没有“贴手”感）；
 * - 松手用上游 COUI 2.3 的 `couiSpring`（ColorOS folme 曲线）回弹，会过冲一点点再停；
 * - 没有底色的普通行不做缩放（整行缩会露出卡片底色，像在抖），改成按下一层淡色 veil、松手弹回。
 *
 * 功能切换胶囊（自带滑动指示器那一族）不要套这个：两层跟手光会和指示器打架。
 */

/** 松手回弹：走上游 COUI 弹簧。 */
private val MoBounceSpec = MoMotion.press

/** 按下瞬间：快，不给延迟。 */
private val MoGrabSpec = tween<Float>(durationMillis = 70, easing = FastOutSlowInEasing)

/** 蓝色控件上的柔光相位：0→1 一轮，光带从左扫到右。 */
@Composable
fun rememberMoGlowPhase(enabled: Boolean = true, periodMillis: Int = 2200): State<Float> {
    if (!enabled) return remember { mutableStateOf(0f) }
    val transition = rememberInfiniteTransition(label = "mo-btn-glow")
    return transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = periodMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "mo-btn-glow-phase",
    )
}

/**
 * 点击 + 按压跟手回弹的统一入口。
 *
 * @param glowBase 非空时在底下画这层色并让浅色光带跟手扫动；null 表示只做按压反馈（已有底色的行用它）。
 * @param scaleDown 按下时的缩放，默认 0.965；不想要缩放传 1f。
 */
@Composable
fun Modifier.moTap(
    enabled: Boolean = true,
    glowBase: Color? = null,
    shape: RoundedCornerShape = RoundedCornerShape(50),
    indication: Indication? = null,
    scaleDown: Float = 0.965f,
    onClick: () -> Unit,
): Modifier {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()

    val grab by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = if (pressed) MoGrabSpec else MoBounceSpec,
        label = "mo-glow-grab",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) scaleDown else 1f,
        animationSpec = MoBounceSpec,
        label = "mo-press-scale",
    )
    val pressedVeil by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = if (pressed) MoGrabSpec else MoBounceSpec,
        label = "mo-press-veil",
    )

    val touchX = remember { mutableFloatStateOf(Float.NaN) }
    val phase = rememberMoGlowPhase(glowBase != null)
    val shine = COUITheme.colorScheme.labelPrimary

    var m = this.graphicsLayer {
        if (glowBase != null) {
            scaleX = scale
            scaleY = scale
        }
    }

    if (glowBase == null) {
        m = m.drawBehind {
            if (pressedVeil > 0.01f) {
                drawRect(color = shine.copy(alpha = 0.10f * pressedVeil), size = size)
            }
        }
    }

    if (glowBase != null) {
        m = m
            .clip(shape)
            .drawBehind {
                val w = size.width
                val h = size.height
                val radius = CornerRadius(h / 2f)
                drawRoundRect(color = glowBase, cornerRadius = radius, size = size)

                val band = (w * 0.5f).coerceAtLeast(56f)
                val auto = -band + (w + band * 2f) * phase.value
                val finger = if (touchX.floatValue.isNaN()) auto else touchX.floatValue - band / 2f
                // grab=1：光带钉在手指下（跟手）；grab=0：回到自动循环；中间值就是松手后的回弹轨迹
                val x = auto + (finger - auto) * grab
                drawRoundRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            shine.copy(alpha = 0f),
                            shine.copy(alpha = 0.22f),
                            shine.copy(alpha = 0f),
                        ),
                        start = Offset(x, 0f),
                        end = Offset(x + band, 0f),
                    ),
                    cornerRadius = radius,
                    size = size,
                )
            }
    }

    return m
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val change = event.changes.firstOrNull() ?: continue
                    touchX.floatValue = change.position.x
                }
            }
        }
        .clickable(
            enabled = enabled,
            interactionSource = interaction,
            indication = indication,
            onClick = onClick,
        )
}

/** 浅色底 + 强调色字 + 跟手柔光 + 按压回弹的胶囊按钮；行内动作按钮用它。 */
@Composable
fun MoGlowButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    glow: Boolean = true,
    horizontalPadding: Int = 16,
    verticalPadding: Int = 9,
) {
    Text(
        label,
        style = COUITheme.textStyles.bodyS.copy(fontWeight = FontWeight.Medium),
        color = MoMetrics.accent,
        maxLines = 1,
        modifier = modifier
            .moTap(
                glowBase = MoMetrics.accent.copy(alpha = if (glow) 0.14f else 0f),
                onClick = onClick,
            )
            .padding(horizontal = horizontalPadding.dp, vertical = verticalPadding.dp),
    )
}
