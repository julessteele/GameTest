package engine.world.serializableTiledData

import kotlinx.serialization.Serializable

@Serializable
data class TiledTilesetRef(val firstGid: Int, val source: String? = null)
