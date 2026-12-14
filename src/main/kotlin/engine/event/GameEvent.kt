package engine.event

sealed interface GameEvent {
    // List all types of events here
    data class EventKeyDown(val key: Int) : GameEvent
    data class EventKeyUp(val key: Int) : GameEvent
    data class EventGameCrash(val cause: String) : GameEvent
}