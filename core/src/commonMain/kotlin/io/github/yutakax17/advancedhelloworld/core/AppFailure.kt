package io.github.yutakax17.advancedhelloworld.core

public sealed interface AppFailure {
    public val message: String
    public val retryDirective: RetryDirective

    public data class Connectivity(
        override val message: String,
    ) : AppFailure {
        override val retryDirective: RetryDirective = RetryDirective.RETRY
    }

    public data class Remote(
        public val statusCode: Int,
        override val message: String,
    ) : AppFailure {
        override val retryDirective: RetryDirective =
            when (statusCode) {
                401, 403 -> RetryDirective.WAIT_FOR_AUTHENTICATION
                408, 429 -> RetryDirective.RETRY
                in 500..599 -> RetryDirective.RETRY
                else -> RetryDirective.DO_NOT_RETRY
            }
    }

    public data class InvalidData(
        override val message: String,
    ) : AppFailure {
        override val retryDirective: RetryDirective = RetryDirective.DO_NOT_RETRY
    }

    public data class Unexpected(
        override val message: String,
    ) : AppFailure {
        override val retryDirective: RetryDirective = RetryDirective.RETRY
    }
}
