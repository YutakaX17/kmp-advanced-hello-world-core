package io.github.yutakax17.advancedhelloworld.core.testing

import io.github.yutakax17.advancedhelloworld.core.Clock
import io.github.yutakax17.advancedhelloworld.core.Connectivity
import io.github.yutakax17.advancedhelloworld.core.Logger
import io.github.yutakax17.advancedhelloworld.core.UuidGenerator

public class FakeClock(
    public var currentEpochMilliseconds: Long = 0,
) : Clock {
    override fun nowEpochMilliseconds(): Long = currentEpochMilliseconds
}

public class SequenceUuidGenerator(
    values: Iterable<String>,
) : UuidGenerator {
    private val remaining: MutableList<String> = values.toMutableList()

    override fun randomUuid(): String =
        checkNotNull(remaining.removeFirstOrNull()) {
            "no UUID values remain"
        }
}

public class FakeConnectivity(
    public var online: Boolean = true,
) : Connectivity {
    override fun isOnline(): Boolean = online
}

public class RecordingLogger : Logger {
    public val debugMessages: MutableList<String> = mutableListOf()
    public val warnings: MutableList<String> = mutableListOf()
    public val errors: MutableList<String> = mutableListOf()

    override fun debug(message: String) {
        debugMessages += message
    }

    override fun warn(
        message: String,
        cause: Throwable?,
    ) {
        warnings += message
    }

    override fun error(
        message: String,
        cause: Throwable?,
    ) {
        errors += message
    }
}
