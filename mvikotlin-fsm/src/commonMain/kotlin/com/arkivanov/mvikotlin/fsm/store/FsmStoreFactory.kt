package com.arkivanov.mvikotlin.fsm.store

import com.arkivanov.mvikotlin.core.store.Bootstrapper
import com.arkivanov.mvikotlin.core.store.Executor
import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory

/**
 * A [StoreFactory] that wraps another factory and enforces an [FsmSpec] over each created [Store].
 *
 * @param delegate the wrapped [StoreFactory]
 * @param spec the finite-state-machine specification
 * @param timeSource clock used for timeout eviction (injectable for deterministic testing)
 */
class FsmStoreFactory(
    private val delegate: StoreFactory,
    private val spec: FsmSpec,
    private val timeSource: TimeSource = TimeSource { 0L }
) : StoreFactory by delegate {

    override fun <Intent : Any, Action : Any, Message : Any, State : Any, Label : Any> create(
        name: String?,
        autoInit: Boolean,
        initialState: State,
        bootstrapper: Bootstrapper<Action>?,
        executorFactory: () -> Executor<Intent, Action, State, Message, Label>,
        reducer: Reducer<State, Message>
    ): Store<Intent, State, Label> = TODO("Implement FsmStoreFactory")
}
