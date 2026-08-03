package io.github.yutakax17.advancedhelloworld.core

import kotlin.test.Test
import kotlin.test.assertEquals

class DatabaseLifecycleTest {
    @Test
    fun transactionReturnsBlockResult() {
        val runner =
            object : TransactionRunner {
                override fun <T> transaction(block: () -> T): T = block()
            }

        assertEquals("committed", runner.transaction { "committed" })
    }
}
