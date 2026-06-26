package com.arkivanov.mvikotlin.transform.store

/**
 * A pluggable policy that transforms values flowing through a [com.arkivanov.mvikotlin.core.store.Store].
 *
 * Each method receives a value of one of the store event types and returns a replacement value of the
 * same runtime type. All methods default to the identity transformation, so an implementation may
 * override only the event types it cares about.
 *
 * Implementations must return a value assignable to the original type parameter of the store (the
 * decorator casts the returned value back to the corresponding type).
 */
interface EventTransformer {

    fun transformIntent(intent: Any): Any = intent

    fun transformAction(action: Any): Any = action

    fun transformMessage(message: Any): Any = message

    fun transformLabel(label: Any): Any = label

    fun transformState(state: Any): Any = state
}
