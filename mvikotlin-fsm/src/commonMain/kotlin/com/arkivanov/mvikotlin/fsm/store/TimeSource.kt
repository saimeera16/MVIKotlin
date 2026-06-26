package com.arkivanov.mvikotlin.fsm.store

/**
 * Abstraction over the current time in milliseconds, injectable so tests can drive
 * timeout-based eviction deterministically with a fake clock.
 */
fun interface TimeSource {
    fun nowMillis(): Long
}
