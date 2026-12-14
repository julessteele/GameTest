package engine.world.serializableTiledData.tileProperties

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class TiledProperty(val name: String, val type: String, val value: JsonElement)
