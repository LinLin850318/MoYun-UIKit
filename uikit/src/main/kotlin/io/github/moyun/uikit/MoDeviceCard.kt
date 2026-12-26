package io.github.moyun.uikit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * 倾斜的产品图：机身向左倾 8°、带 9° 纵向透视和 1.08 倍放大，
 * 看起来是「立在卡片上」而不是贴图。图本身请用透明底的 PNG/WebP。
 */
@Composable
fun MoTiltedImage(
    bitmap: ImageBitmap?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Dp = 104.dp,
) {
    Box(
        modifier
            .size(size)
            .graphicsLayer {
                rotationZ = -8f
                rotationY = 9f
                cameraDistance = 14f * density
                scaleX = 1.08f
                scaleY = 1.08f
            },
        contentAlignment = Alignment.Center,
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap,
                contentDescription = contentDescription,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxWidth().height(size),
            )
        }
    }
}

/**
 * 机型主卡：左边名称 + 状态胶囊 + 副标题 + 一行主色动作，右边倾斜产品图。
 *
 * 这是工具箱里总览、能力、固件详情三处共用的那张卡，抽出来给外部接入时保持同样的比例：
 * 卡片 26dp 圆角、内边距 18/16、图 104dp。
 */
@Composable
fun MoDeviceCard(
    title: String,
    subtitle: String = "",
    modifier: Modifier = Modifier,
    chip: String? = null,
    chipColor: Color = MoMetrics.accent,
    actionText: String = "",
    onAction: (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    art: ImageBitmap? = null,
    artDescription: String? = title,
    trailing: (@Composable () -> Unit)? = null,
) {
    val tone = COUITheme.colorScheme
    val dark = tone.isDark
    val bg = if (dark) {
        Brush.linearGradient(listOf(Color(0xFF2A2724), Color(0xFF201E1C)))
    } else {
        Brush.linearGradient(listOf(Color(0xFFFFF3E7), Color(0xFFFFFCF8)))
    }
    val tap = if (onClick != null) {
        Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
        ) { onClick() }
    } else Modifier

    Box(
        modifier
            .fillMaxWidth()
            .heightIn(min = 118.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(bg)
            .then(tap),
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 18.dp, end = 10.dp, top = 16.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        title,
                        fontSize = 24.sp,
                        lineHeight = 30.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = tone.labelPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    if (!chip.isNullOrBlank()) {
                        Spacer(Modifier.width(8.dp))
                        Text(
                            chip,
                            fontSize = 13.sp,
                            color = chipColor,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(chipColor.copy(alpha = if (dark) 0.22f else 0.12f))
                                .padding(horizontal = 10.dp, vertical = 3.dp),
                        )
                    }
                }
                if (subtitle.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        subtitle,
                        fontSize = 15.sp,
                        color = tone.labelSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (actionText.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .then(
                                if (onAction != null) {
                                    Modifier.clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                    ) { onAction() }
                                } else Modifier,
                            )
                            .padding(vertical = 2.dp),
                    ) {
                        Box(
                            Modifier
                                .size(18.dp)
                                .clip(RoundedCornerShape(50))
                                .background(MoMetrics.accent),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("↑", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(7.dp))
                        Text(
                            actionText,
                            fontSize = 16.sp,
                            color = MoMetrics.accent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(" ›", fontSize = 16.sp, color = MoMetrics.accent)
                    }
                }
            }
            Spacer(Modifier.width(6.dp))
            MoTiltedImage(bitmap = art, contentDescription = artDescription)
        }
        trailing?.let { it() }
    }
}
