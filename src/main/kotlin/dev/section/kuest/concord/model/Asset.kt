package dev.section.kuest.concord.model

abstract class Asset(
    val id: String,
    val name: String,
    val startPrice: Double
) {
    abstract val type: AssetType

    abstract fun describe(): String
}