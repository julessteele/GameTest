package engine.event

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

object EventBus {

    private val mutableEventsFlow = MutableSharedFlow<GameEvent>(extraBufferCapacity = 64)
    val events = mutableEventsFlow.asSharedFlow()

    suspend fun publish(event: GameEvent) = mutableEventsFlow.emit(event)

    fun tryPublish(event: GameEvent): Boolean = mutableEventsFlow.tryEmit(event)

    inline fun <reified T : GameEvent> subscribe(): Flow<T> = events.filterIsInstance<T>()

    // Cancel the returned Job (or the scope) to unsubscribe
    inline fun <reified T : GameEvent> startListener(scope: CoroutineScope, crossinline handler: suspend (T) -> Unit): Job = scope.launch(start = CoroutineStart.UNDISPATCHED) {
        // UNDISPATCHED: we're subscribed before on() returns
        subscribe<T>().collect { event ->
            try {
                handler(event)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // one bad event shouldn't kill the subscription
                println("Handler failed for $event: $e")
            }
        }
    }
}
