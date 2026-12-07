package dev.section.kuest.concord.model

import kotlin.time.Instant

data class Price(
    val assetId: String,
    val marketName: String,
    val value: Double,
    val timestamp: Instant
)
