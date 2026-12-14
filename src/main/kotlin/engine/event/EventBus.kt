package engine.event

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance

object EventBus {

    // extraBufferCapacity ensures emit() doesn't suspend if no one is listening yet
    private val mutableEventsFlow = MutableSharedFlow<GameEvent>(extraBufferCapacity = 64)
    // Represents events as read only
    val events = mutableEventsFlow.asSharedFlow()

    suspend fun publish(event: GameEvent) {
        mutableEventsFlow.emit(event)
    }

    // TODO FINISH BUS EVENTS
    inline fun <reified T : GameEvent> subscribe() = events.filterIsInstance<T>()
}
