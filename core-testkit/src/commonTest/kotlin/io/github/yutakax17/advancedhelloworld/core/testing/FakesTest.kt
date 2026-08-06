package io.github.yutakax17.advancedhelloworld.core.testing

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FakesTest {
    @Test
    fun suppliesDeterministicClockAndUuids() {
        val clock = FakeClock(42)
        val uuids = SequenceUuidGenerator(listOf("first", "second"))

        assertEquals(42, clock.nowEpochMilliseconds())
        assertEquals("first", uuids.randomUuid())
        assertEquals("second", uuids.randomUuid())
        assertFailsWith<IllegalStateException> { uuids.randomUuid() }
    }
}
