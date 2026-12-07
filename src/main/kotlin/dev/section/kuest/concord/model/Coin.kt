package dev.section.kuest.concord.model

class Coin(
    id: String,
    name: String,
    startPrice: Double,
    val symbol: String,
    val volatility: Double
) : Asset(id, name, startPrice) {
    override val type = AssetType.COIN

    override fun describe() = "$name ($symbol)"
}