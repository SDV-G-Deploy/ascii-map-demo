package com.example.asciimapdemo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.asciimapdemo.theme.Palette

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
