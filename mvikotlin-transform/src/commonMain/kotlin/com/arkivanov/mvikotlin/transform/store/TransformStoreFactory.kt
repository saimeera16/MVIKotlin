package com.arkivanov.mvikotlin.transform.store

import com.arkivanov.mvikotlin.core.store.Bootstrapper
import com.arkivanov.mvikotlin.core.store.Executor
import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory

/**
 * An implementation of [StoreFactory] that wraps another [StoreFactory] and applies the provided
 * [EventTransformer] to the values flowing through the created [Store]s.
 *
 * @param delegate a [StoreFactory] that will be wrapped by this factory
 * @param transformer an [EventTransformer] applied to intents, actions, messages, labels and states
 */
class TransformStoreFactory(
    private val delegate: StoreFactory,
    private val transformer: EventTransformer
) : StoreFactory by delegate {

    override fun <Intent : Any, Action : Any, Message : Any, State : Any, Label : Any> create(
        name: String?,
        autoInit: Boolean,
        initialState: State,
        bootstrapper: Bootstrapper<Action>?,
        executorFactory: () -> Executor<Intent, Action, State, Message, Label>,
        reducer: Reducer<State, Message>
    ): Store<Intent, State, Label> = TODO("Implement TransformStoreFactory")
}
