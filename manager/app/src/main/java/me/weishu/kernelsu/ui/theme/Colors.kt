package me.weishu.kernelsu.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

val keyColorOptions = listOf(
    Color(0xFFF44336).toArgb(),
    Color(0xFFE91E63).toArgb(),
    Color(0xFF9C27B0).toArgb(),
    Color(0xFF673AB7).toArgb(),
    Color(0xFF3F51B5).toArgb(),
    Color(0xFF2196F3).toArgb(),
    Color(0xFF00BCD4).toArgb(),
    Color(0xFF009688).toArgb(),
    Color(0xFF4FAF50).toArgb(),
    Color(0xFFFFEB3B).toArgb(),
    Color(0xFFFFC107).toArgb(),
    Color(0xFFFF9800).toArgb(),
    Color(0xFF795548).toArgb(),
    Color(0xFF607D8F).toArgb(),
    Color(0xFFFF9CA8).toArgb(),
)

/**
 * 命名主题预设。
 *
 * 原来配色是三件事分开调的：主色、调色板风格、明暗模式。组合空间很大，但用户
 * 想快速换一套「整体感觉」时要逐个试。这里把常用的组合固定下来，点一下三个值一起变。
 */
data class ThemePreset(
    val id: String,
    val name: String,
    val keyColor: Long,
    val paletteStyle: String,
    val colorMode: Int
)

val themePresets = listOf(
    ThemePreset("mist",     "雾泉", 0xFF006699, "TonalSpot",  0),
    ThemePreset("celadon",  "青瓷", 0xFF2F7966, "Vibrant",    1),
    ThemePreset("dusk",     "暮云", 0xFF6B5B95, "Expressive", 2),
    ThemePreset("sakura",   "樱粉", 0xFFE8A0BF, "TonalSpot",  1),
    ThemePreset("amber",    "琥珀", 0xFFC98A2E, "Neutral",    0),
    ThemePreset("mocha",    "摩卡", 0xFF8B5E3C, "Neutral",    2),
    ThemePreset("graphite", "石墨", 0xFF5A6672, "Neutral",    6),
    ThemePreset("abyss",    "深海", 0xFF167F94, "TonalSpot",  2),
)

// trigger build
