package com.arkivanov.mvikotlin.fsm.store

/**
 * Finite-state-machine specification enforced by [FsmStoreFactory]. Values are passed as [Any]
 * (the decorator works for any store State/Action type); implementations cast to concrete types.
 */
interface FsmSpec {

    /** The initial FSM state; must equal the store's initial state. */
    fun initialState(): Any

    /** True if a transition from [from] to [to] is currently legal. */
    fun isValidTransition(from: Any, to: Any): Boolean

    /**
     * True if [to] is not legal from [from] now but could become legal after an intervening
     * transition (the producing message arrived out of order and should be buffered).
     * If a transition is invalid and NOT reachable it is rejected immediately with a violation.
     */
    fun isReachable(from: Any, to: Any): Boolean

    /** The label emitted when a transition from [from] to [attempted] is rejected or evicted. */
    fun onViolation(from: Any, attempted: Any): Any

    /** Intent/action value that resets the machine. */
    fun resetAction(): Any = "__reset__"

    /** Milliseconds a buffered message may wait before it is evicted as a violation. */
    fun timeoutMillis(): Long = 5000L
}
