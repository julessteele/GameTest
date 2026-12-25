package engine.event

sealed interface GameEvent {
    // List all types of events here
    data class EventGameCrash(val cause: String) : GameEvent
}