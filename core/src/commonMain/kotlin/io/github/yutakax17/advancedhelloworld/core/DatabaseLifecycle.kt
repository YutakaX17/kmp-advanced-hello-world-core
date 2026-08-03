package io.github.yutakax17.advancedhelloworld.core

/** Lifecycle boundary for a platform-owned database driver. */
public fun interface DatabaseLifecycle {
    public fun close()
}

/**
 * Feature repositories use this boundary when several database mutations must
 * either all succeed or all roll back.
 */
public interface TransactionRunner {
    public fun <T> transaction(block: () -> T): T
}
