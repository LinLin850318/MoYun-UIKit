package io.github.moyun.uikit

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.ColorSchemeMode
import io.github.suqi8.coui.kmp.theme.ThemeController

/**
 * 库的根主题：把这个 Composable 包在 Activity / Fragment 的内容外面即可。
 *
 * 配色、字阶、组件默认值全部来自 COUI（ColorOS 那套材质），库只做版式与组合。
 * [keyColor] 传一个种子色，整套浅/深色会按它派生；不传就用 COUI 原生配色。
 */
@Composable
fun MoTheme(
    dark: Boolean = isSystemInDarkTheme(),
    keyColor: Color? = null,
    content: @Composable () -> Unit,
) {
    val mode = if (dark) ColorSchemeMode.Dark else ColorSchemeMode.Light
    val controller = remember(mode, keyColor) {
        if (keyColor != null) ThemeController(mode, keyColor = keyColor) else ThemeController(mode)
    }
    COUITheme(controller = controller) { content() }
}
