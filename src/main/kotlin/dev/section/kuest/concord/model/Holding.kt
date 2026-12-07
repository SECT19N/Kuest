package dev.section.kuest.concord.model

data class Holding(
    val asset: Asset,
    val quantity: Double,
    val avgBuyPrice: Double,
) {
    fun withBuy(qty: Double, unitCost: Double): Holding {
        val newQty = quantity + qty
        val newAvg = (quantity * avgBuyPrice + qty * unitCost) / newQty
        return copy(quantity = newQty, avgBuyPrice = newAvg)
    }

    fun withSell(qty: Double): Holding = copy(quantity = quantity - qty)
}
