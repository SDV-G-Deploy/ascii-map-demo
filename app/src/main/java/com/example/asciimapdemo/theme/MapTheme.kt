package com.example.asciimapdemo.theme

import androidx.compose.ui.graphics.Color
import com.example.asciimapdemo.model.TileColorRole

enum class MapTheme {
    Dark,
    Amber
}

data class Palette(
    val background: Color,
    val foreground: Color,
    val buttonBg: Color,
    val buttonFg: Color,
    val accent: Color,
    val sand: Color,
    val growth: Color,
    val stone: Color,
    val hazard: Color,
    val player: Color
) {
    fun colorFor(role: TileColorRole): Color = when (role) {
        TileColorRole.Sand -> sand
        TileColorRole.Growth -> growth
        TileColorRole.Stone -> stone
        TileColorRole.Hazard -> hazard
        TileColorRole.Player -> player
    }
}

val darkPalette = Palette(
    background = Color(0xFF101418),
    foreground = Color(0xFFD6E3F0),
    buttonBg = Color(0xFF1D2630),
    buttonFg = Color(0xFFD6E3F0),
    accent = Color(0xFF66D9EF),
    sand = Color(0xFFE2C79A),
    growth = Color(0xFF8BCF93),
    stone = Color(0xFFA8B2BD),
    hazard = Color(0xFFE48B8B),
    player = Color(0xFFC69DFF)
)

val amberPalette = Palette(
    background = Color(0xFF2E2516),
    foreground = Color(0xFFFFE7C4),
    buttonBg = Color(0xFF6B5230),
    buttonFg = Color(0xFFFFF1D9),
    accent = Color(0xFFFFC46B),
    sand = Color(0xFFFFE1B4),
    growth = Color(0xFFAED9A3),
    stone = Color(0xFFC3B9AB),
    hazard = Color(0xFFE9A0A0),
    player = Color(0xFFC39BFF)
)

fun paletteFor(theme: MapTheme): Palette =
    if (theme == MapTheme.Dark) darkPalette else amberPalette
