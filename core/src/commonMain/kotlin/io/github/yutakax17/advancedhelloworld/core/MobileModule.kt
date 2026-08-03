package io.github.yutakax17.advancedhelloworld.core

private val MODULE_ID_PATTERN: Regex = Regex("^[a-z][a-z0-9-]*$")

public const val MOBILE_MODULE_CONTRACT_VERSION: Int = 1

/**
 * Stable metadata exported by an independently published mobile feature.
 *
 * The Android assembler validates this descriptor against its build manifest.
 */
public data class MobileModule(
    public val id: String,
    public val contractVersion: Int = MOBILE_MODULE_CONTRACT_VERSION,
    public val syncContributor: SyncContributor? = null,
) {
    init {
        require(MODULE_ID_PATTERN.matches(id)) {
            "module id must use lower-case letters, digits, and hyphens"
        }
        require(contractVersion == MOBILE_MODULE_CONTRACT_VERSION) {
            "unsupported mobile module contract: $contractVersion"
        }
    }
}
