package demo.ui

import web.events.Event
import web.events.EventTarget
import web.events.EventType
import web.events.addEventHandler

/**
 * Subscribes [handler] to [type] on this target and returns the matching unsubscribe action.
 *
 * `addEventHandler` is kotlin-wrappers' public subscription API (the typed `addEventListener`
 * adapters are internal since 2026.11.4); it already hands back the teardown, so call sites that
 * unregister — `holder.onUnmount` — do not have to keep the listener around themselves. The alias
 * stays because a dozen examples subscribe inline and one name reads better than the long form.
 */
fun <E : Event> EventTarget.listen(type: EventType<E>, handler: (E) -> Unit): () -> Unit =
    addEventHandler(type, handler)
