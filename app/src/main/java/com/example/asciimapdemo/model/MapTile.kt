package com.example.asciimapdemo.model

enum class MapTile(
    val glyph: Char,
    val passable: Boolean,
    val colorRole: TileColorRole
) {
    Wall('#', passable = false, colorRole = TileColorRole.Stone),
    Sand('.', passable = true, colorRole = TileColorRole.Sand),
    Brush(':', passable = true, colorRole = TileColorRole.Growth),
    Ridge('=', passable = true, colorRole = TileColorRole.Stone),
    Water('~', passable = true, colorRole = TileColorRole.Growth),
    Path('/', passable = true, colorRole = TileColorRole.Stone),
    Marker('*', passable = true, colorRole = TileColorRole.Hazard),
    Poi('%', passable = true, colorRole = TileColorRole.Hazard),
    Empty(' ', passable = true, colorRole = TileColorRole.Sand);

    companion object {
        private val byGlyph = entries.associateBy { it.glyph }
        fun fromGlyph(glyph: Char): MapTile = byGlyph[glyph] ?: Empty
    }
}

enum class TileColorRole {
    Sand,
    Growth,
    Stone,
    Hazard,
    Player
}
