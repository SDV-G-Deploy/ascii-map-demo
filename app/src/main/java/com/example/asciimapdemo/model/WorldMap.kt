package com.example.asciimapdemo.model

data class Position(val x: Int, val y: Int)

class WorldMap(private val rows: List<String>) {
    val width: Int = rows.firstOrNull()?.length ?: 0
    val height: Int = rows.size

    fun inBounds(position: Position): Boolean =
        position.y in rows.indices && position.x in 0 until width

    fun tileAt(position: Position): MapTile {
        if (!inBounds(position)) return MapTile.Wall
        return MapTile.fromGlyph(rows[position.y][position.x])
    }

    companion object {
        fun demo() = WorldMap(
            listOf(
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
        )
    }
}
