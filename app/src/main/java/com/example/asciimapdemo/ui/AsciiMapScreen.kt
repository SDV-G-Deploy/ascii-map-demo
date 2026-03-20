package com.example.asciimapdemo.ui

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.systemBarsPadding
import com.example.asciimapdemo.control.GameEngine
import com.example.asciimapdemo.control.InputIntent
import com.example.asciimapdemo.control.MoveDirection
import com.example.asciimapdemo.renderer.AsciiMapRenderer
import com.example.asciimapdemo.theme.MapTheme
import com.example.asciimapdemo.theme.paletteFor

@Composable
fun AsciiMapScreen() {
    var theme by remember { mutableStateOf(MapTheme.Amber) }
    val engine = remember { GameEngine() }
    var gameState by remember { mutableStateOf(engine.state) }

    val palette = paletteFor(theme)

    fun stepMove(direction: MoveDirection) {
        engine.submit(InputIntent.Move(direction))
        engine.update()
        gameState = engine.state
    }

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
                text = AsciiMapRenderer.render(gameState, palette),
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
                onUp = { stepMove(MoveDirection.Up) },
                onDown = { stepMove(MoveDirection.Down) },
                onLeft = { stepMove(MoveDirection.Left) },
                onRight = { stepMove(MoveDirection.Right) }
            )
        }
    }
}
