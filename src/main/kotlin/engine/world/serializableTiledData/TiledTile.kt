package engine.world.serializableTiledData

import kotlinx.serialization.Serializable
import engine.world.serializableTiledData.tileProperties.TiledProperty

@Serializable
data class TiledTile(val id: Int, val properties: List<TiledProperty> = emptyList())
