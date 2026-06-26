package com.arkivanov.mvikotlin.fsm.store

/**
 * Pluggable finite-state-machine specification describing which store state transitions
 * are legal. Values are passed as [Any] (the decorator works for any store State/Action type)
 * and implementations cast to their concrete types.
 */
interface FsmSpec {

    /** True if applying a message that would move the store from [from] to [to] is a legal transition now. */
    fun isLegal(from: Any, to: Any): Boolean

    /**
     * True if [to] is not legal right now but could become legal after some intervening transition
     * (i.e. the message arrived out of order and should be buffered rather than rejected).
     */
    fun isReachable(from: Any, to: Any): Boolean

    /** True if [action] resets the machine (clears buffered messages and resynchronizes). */
    fun isReset(action: Any): Boolean

    /** The label to emit when a transition from [from] to [to] is rejected or a buffered message is evicted. */
    fun violation(from: Any, to: Any): Any

    /** Milliseconds a buffered message may wait before it is evicted as a violation. */
    val timeoutMillis: Long
}
