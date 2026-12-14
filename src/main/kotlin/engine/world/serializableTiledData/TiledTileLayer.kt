package engine.world.serializableTiledData

import kotlinx.serialization.Serializable

@Serializable
data class TiledTileLayer(
    val name: String,
    val type: String,
    val width: Int = 0,
    val height: Int = 0,
    val data: List<Long> = emptyList()   // Long, not Int: flip flags use the high bits
)
