package dev.section.kuest.concord.model

class Nft(
    id: String,
    name: String,
    startPrice: Double,
    val collection: String,
    val tokenId: String,
    val rarity: Rarity,
) : Asset(id, name, startPrice) {
    override val type = AssetType.NFT

    override fun describe() = "$collection #$tokenId [$rarity]"
}