package com.example.asciimapdemo.state

import com.example.asciimapdemo.model.Position
import com.example.asciimapdemo.model.WorldMap

data class GameState(
    val worldMap: WorldMap,
    val playerPosition: Position,
    val tick: Long = 0L
)
