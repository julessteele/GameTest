package engine.world.serializableTiledData

import kotlinx.serialization.Serializable

@Serializable
data class TiledTileset(
    val firstGid: Int,
    val image: String? = null,
    val imageWidth: Int = 0,
    val imageHeight: Int = 0,
    val tileWidth: Int = 0,
    val tileHeight: Int = 0,
    val columns: Int = 0,
    val tiles: List<TiledTile> = emptyList()
)
