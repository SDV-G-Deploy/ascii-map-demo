package com.example.asciimapdemo.renderer

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.asciimapdemo.model.TileColorRole
import com.example.asciimapdemo.state.GameState
import com.example.asciimapdemo.theme.Palette

object AsciiMapRenderer {
    fun render(state: GameState, palette: Palette): AnnotatedString = buildAnnotatedString {
        for (y in 0 until state.worldMap.height) {
            for (x in 0 until state.worldMap.width) {
                val isPlayer = state.playerPosition.x == x && state.playerPosition.y == y
                val tile = state.worldMap.tileAt(com.example.asciimapdemo.model.Position(x, y))
                val glyph = if (isPlayer) '@' else tile.glyph
                val role = if (isPlayer) TileColorRole.Player else tile.colorRole
                appendColored(glyph, palette.colorFor(role))
            }
            if (y < state.worldMap.height - 1) append('\n')
        }
    }

    private fun AnnotatedString.Builder.appendColored(char: Char, color: Color) {
        withStyle(style = SpanStyle(color = color)) {
            append(char)
        }
    }
}
