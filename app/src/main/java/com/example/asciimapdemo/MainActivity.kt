package com.example.asciimapdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AsciiMapApp()
        }
    }
}

enum class MapTheme {
    Dark,
    Amber
}

data class Palette(
    val background: Color,
    val foreground: Color,
    val buttonBg: Color,
    val buttonFg: Color,
    val accent: Color
)

private val darkPalette = Palette(
    background = Color(0xFF101418),
    foreground = Color(0xFFD6E3F0),
    buttonBg = Color(0xFF1D2630),
    buttonFg = Color(0xFFD6E3F0),
    accent = Color(0xFF66D9EF)
)

private val amberPalette = Palette(
    background = Color(0xFF2E2516),
    foreground = Color(0xFFFFE7C4),
    buttonBg = Color(0xFF6B5230),
    buttonFg = Color(0xFFFFF1D9),
    accent = Color(0xFFFFC46B)
)

private val mapRows = listOf(
    "####################",
    "#....::....====....#",
    "#..####....=..=..*.#",
    "#..#..#....=..=....#",
    "#..#..#....=..=..###",
    "#..#..######..=....#",
    "#..#..........=....#",
    "#..######..~~~=%...#",
    "#......../..~~=%...#",
    "#..*....../..~=%...#",
    "#..........=====...#",
    "####################"
)

@Composable
fun AsciiMapApp() {
    var theme by remember { mutableStateOf(MapTheme.Amber) }
    var playerX by remember { mutableIntStateOf(1) }
    var playerY by remember { mutableIntStateOf(1) }

    val palette = if (theme == MapTheme.Dark) darkPalette else amberPalette

    fun tryMove(dx: Int, dy: Int) {
        val nx = playerX + dx
        val ny = playerY + dy
        if (ny in mapRows.indices && nx in mapRows[0].indices) {
            val target = mapRows[ny][nx]
            if (target != '#') {
                playerX = nx
                playerY = ny
            }
        }
    }

    val renderedMap = mapRows.mapIndexed { y, row ->
        buildString {
            row.forEachIndexed { x, c ->
                append(if (x == playerX && y == playerY) '@' else c)
            }
        }
    }.joinToString("\n")

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background),
        color = palette.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ASCII Map 20x12",
                    color = palette.accent,
                    style = MaterialTheme.typography.titleMedium
                )
                Button(
                    onClick = {
                        theme = if (theme == MapTheme.Dark) MapTheme.Amber else MapTheme.Dark
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.buttonBg,
                        contentColor = palette.buttonFg
                    )
                ) {
                    Text(if (theme == MapTheme.Dark) "Theme: Dark" else "Theme: Amber")
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = renderedMap,
                color = palette.foreground,
                style = TextStyle(
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp,
                    lineHeight = 18.sp,
                    letterSpacing = 0.sp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 4.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            DirectionControls(
                palette = palette,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(bottom = 10.dp),
                onUp = { tryMove(0, -1) },
                onDown = { tryMove(0, 1) },
                onLeft = { tryMove(-1, 0) },
                onRight = { tryMove(1, 0) }
            )
        }
    }
}

@Composable
fun DirectionControls(
    palette: Palette,
    modifier: Modifier = Modifier,
    onUp: () -> Unit,
    onDown: () -> Unit,
    onLeft: () -> Unit,
    onRight: () -> Unit
) {
    val buttonColors = ButtonDefaults.buttonColors(
        containerColor = palette.buttonBg,
        contentColor = palette.buttonFg
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = onUp, colors = buttonColors, modifier = Modifier.width(112.dp)) {
            Text("Up")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = onLeft, colors = buttonColors, modifier = Modifier.width(112.dp)) {
                Text("Left")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = onRight, colors = buttonColors, modifier = Modifier.width(112.dp)) {
                Text("Right")
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = onDown, colors = buttonColors, modifier = Modifier.width(112.dp)) {
            Text("Down")
        }
    }
}
