package io.github.yutakax17.advancedhelloworld.core

/** A feature-owned synchronization entry point invoked by a platform scheduler. */
public fun interface SyncContributor {
    public suspend fun synchronize(): SyncResult
}

public sealed interface SyncResult {
    public data object Success : SyncResult

    public data class Retry(
        public val reason: String,
    ) : SyncResult

    public data class PermanentFailure(
        public val reason: String,
    ) : SyncResult
}

public enum class RetryDirective {
    RETRY,
    WAIT_FOR_AUTHENTICATION,
    DO_NOT_RETRY,
}
