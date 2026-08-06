package io.github.yutakax17.advancedhelloworld.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class MobileModuleTest {
    @Test
    fun acceptsStableModuleMetadata() {
        val module = MobileModule(id = "messages")

        assertEquals("messages", module.id)
        assertEquals(MOBILE_MODULE_CONTRACT_VERSION, module.contractVersion)
    }

    @Test
    fun rejectsInvalidModuleId() {
        assertFailsWith<IllegalArgumentException> {
            MobileModule(id = "Messages_feature")
        }
    }

    @Test
    fun rejectsUnsupportedContractVersion() {
        assertFailsWith<IllegalArgumentException> {
            MobileModule(id = "messages", contractVersion = 2)
        }
    }
}
