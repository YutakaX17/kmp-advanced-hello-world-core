package io.github.yutakax17.advancedhelloworld.core

public fun interface Clock {
    /** Returns an epoch timestamp in milliseconds. */
    public fun nowEpochMilliseconds(): Long
}

public fun interface UuidGenerator {
    public fun randomUuid(): String
}

public interface Logger {
    public fun debug(message: String)

    public fun warn(
        message: String,
        cause: Throwable? = null,
    )

    public fun error(
        message: String,
        cause: Throwable? = null,
    )
}

public fun interface Connectivity {
    public fun isOnline(): Boolean
}
