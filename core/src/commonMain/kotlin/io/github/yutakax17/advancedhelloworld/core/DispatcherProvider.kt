package io.github.yutakax17.advancedhelloworld.core

import kotlinx.coroutines.CoroutineDispatcher

/**
 * Platform-selected dispatchers used by shared business logic.
 *
 * Implementations belong in an assembler so shared modules never reach directly
 * for a platform global dispatcher.
 */
public interface DispatcherProvider {
    public val default: CoroutineDispatcher
    public val io: CoroutineDispatcher
}
