package dev.section.kuest.concord.model

import dev.section.kuest.concord.market.Market

class Account(
    val user: User,
    val market: Market,
    var cash: Double,
) {
    val holdings = mutableMapOf<String, Holding>()

    fun addHolding(asset: Asset, qty: Double, unitCost: Double) {
        val existing = holdings[asset.id]
        holdings[asset.id] = existing?.withBuy(qty, unitCost) ?: Holding(asset, qty, unitCost)
    }

    fun removeHolding(asset: Asset, qty: Double) {
        val existing = holdings[asset.id] ?: return
        val remaining = existing.withSell(qty)
        if (remaining.quantity <= 0.0) holdings.remove(asset.id) else holdings[asset.id] = remaining
    }

    fun deposit(amount: Double): Result<Unit> {
        if (!amount.isFinite() || amount <= 0 || user.bank < amount) return Result.failure(IllegalStateException("Not enough bank money"))
        user.bank -= amount
        cash += amount
        return Result.success(Unit)
    }

    fun withdraw(amount: Double): Result<Unit> {
        if (!amount.isFinite() || amount <= 0 || cash < amount) return Result.failure(IllegalStateException("Not enough balance"))
        cash -= amount
        user.bank += amount
        return Result.success(Unit)
    }
}