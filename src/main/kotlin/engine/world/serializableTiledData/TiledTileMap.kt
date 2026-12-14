package engine.world.serializableTiledData

import kotlinx.serialization.Serializable

@Serializable
data class TiledTileMap(
    val width: Int,
    val height: Int,
    val tileWidth: Int,
    val tileHeight: Int,
    val layers: List<TiledTileLayer>,
    val tilesets: List<TiledTilesetRef> = emptyList()
)
