package com.arkivanov.mvikotlin.fsm.store

/** Abstraction over elapsed time in milliseconds, injectable for deterministic timeout testing. */
fun interface Clock {
    fun nowMillis(): Long
}

/** Default [Clock] backed by the monotonic time source. */
object SystemClock : Clock {
    private val start = kotlin.time.TimeSource.Monotonic.markNow()
    override fun nowMillis(): Long = start.elapsedNow().inWholeMilliseconds
}
