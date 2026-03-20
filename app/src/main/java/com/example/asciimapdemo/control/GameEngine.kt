package com.example.asciimapdemo.control

import com.example.asciimapdemo.model.Position
import com.example.asciimapdemo.model.WorldMap
import com.example.asciimapdemo.state.GameState

enum class MoveDirection(val dx: Int, val dy: Int) {
    Up(0, -1),
    Down(0, 1),
    Left(-1, 0),
    Right(1, 0)
}

sealed interface InputIntent {
    data class Move(val direction: MoveDirection) : InputIntent
}

class GameEngine(
    private val worldMap: WorldMap = WorldMap.demo(),
    spawnPosition: Position = Position(1, 1)
) {
    private val queuedIntents = ArrayDeque<InputIntent>()

    var state: GameState = GameState(
        worldMap = worldMap,
        playerPosition = spawnPosition
    )
        private set

    fun submit(intent: InputIntent) {
        queuedIntents += intent
    }

    fun update() {
        while (queuedIntents.isNotEmpty()) {
            when (val intent = queuedIntents.removeFirst()) {
                is InputIntent.Move -> processMove(intent.direction)
            }
        }
        state = state.copy(tick = state.tick + 1)
    }

    private fun processMove(direction: MoveDirection) {
        val next = Position(
            x = state.playerPosition.x + direction.dx,
            y = state.playerPosition.y + direction.dy
        )
        if (canOccupy(next)) {
            state = state.copy(playerPosition = next)
        }
    }

    private fun canOccupy(position: Position): Boolean {
        if (!worldMap.inBounds(position)) return false
        return worldMap.tileAt(position).passable
    }
}
