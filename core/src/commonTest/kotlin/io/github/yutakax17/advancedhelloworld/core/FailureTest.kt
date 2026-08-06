package io.github.yutakax17.advancedhelloworld.core

import kotlin.test.Test
import kotlin.test.assertEquals

class FailureTest {
    @Test
    fun retriesTransientRemoteFailures() {
        assertEquals(
            RetryDirective.RETRY,
            AppFailure.Remote(statusCode = 503, message = "Unavailable").retryDirective,
        )
        assertEquals(
            RetryDirective.RETRY,
            AppFailure.Remote(statusCode = 429, message = "Rate limited").retryDirective,
        )
    }

    @Test
    fun doesNotRetryValidationFailures() {
        assertEquals(
            RetryDirective.DO_NOT_RETRY,
            AppFailure.Remote(statusCode = 400, message = "Invalid").retryDirective,
        )
    }

    @Test
    fun authenticationRequiresUserOrCredentialRecovery() {
        assertEquals(
            RetryDirective.WAIT_FOR_AUTHENTICATION,
            AppFailure.Remote(statusCode = 401, message = "Unauthorized").retryDirective,
        )
    }
}
