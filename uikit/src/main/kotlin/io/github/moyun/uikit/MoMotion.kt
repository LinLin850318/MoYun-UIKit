package io.github.moyun.uikit

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.delay

/**
 * 动效口径：进场 260ms、退场 200ms，曲线 cubic-bezier(0.33, 0, 0, 1)。
 * 位移量小、透明度带上，动完就停，不做循环动画，也不做缩放式按压。
 */
object MoMotion {
    const val ENTER_MS = 260
    const val EXIT_MS = 200
    const val STAGGER_MS = 24
    const val MAX_STAGGER = 8

    val emphasized: Easing = CubicBezierEasing(0.33f, 0f, 0f, 1f)
    val standard: Easing = CubicBezierEasing(0.4f, 0f, 0.4f, 1f)
    val decelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)

    /** 列表第 index 项的入场延迟，超过 8 项就不再累加。 */
    fun stagger(index: Int): Int = (index.coerceAtLeast(0) % MAX_STAGGER) * STAGGER_MS
}

/**
 * 进场动效：透明度 0→1 + 垂直位移回正 + 轻微放大到 1。
 * [key] 变化时重播一次；同一个 key 只播一遍。
 */
@Composable
fun Modifier.moEnter(
    key: Any?,
    slideDp: Float = 16f,
    delayMs: Int = 0,
    scaleFrom: Float = 0.97f,
): Modifier {
    val anim = remember(key) { Animatable(0f) }
    LaunchedEffect(key) {
        if (delayMs > 0) delay(delayMs.toLong())
        anim.animateTo(1f, tween(MoMotion.ENTER_MS, easing = MoMotion.emphasized))
    }
    val p = anim.value
    return this.graphicsLayer {
        alpha = p
        translationY = (1f - p) * slideDp * density
        val s = scaleFrom + (1f - scaleFrom) * p
        scaleX = s
        scaleY = s
    }
}
