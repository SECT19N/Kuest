package dev.section.kuest.concord.market

import dev.section.kuest.concord.model.*
import kotlin.time.Clock

class Market(
    val name: String,
    val feePercent: Double,
    val supportedTypes: Set<AssetType>,
) {
    private val listed = mutableMapOf<String, Asset>()
    private val accounts = mutableMapOf<String, Account>()
    private val latest = mutableMapOf<String, Price>()

    fun list(asset: Asset) {
        require(asset.type in supportedTypes) { "$name can't list ${asset.type}" }
        require(asset.id !in listed) { "${asset.name} is already listed on $name" }

        listed[asset.id] = asset
        latest[asset.id] = Price(asset.id, name, asset.startPrice, Clock.System.now())
    }

    fun priceOf(assetId: String): Price? = latest[assetId]

    fun onPrice(price: Price) {
        latest[price.assetId] = price
    }

    fun openAccount(user: User, startingCash: Double): Account {
        require(user.id !in accounts) { "${user.name} already has an account on $name" }

        val account = Account(user, this, startingCash)
        accounts[user.id] = account
        user.accounts[name] = account
        return account
    }

    fun buy(account: Account, asset: Asset, qty: Double): Result<Unit> {
        if (account.market != this) {
            return Result.failure(IllegalStateException("This account doesn't belong to this market"))
        } else if (listed[asset.id] == null) {
            return Result.failure(IllegalStateException("${asset.name} doesn't exists in this market"))
        } else if (!qty.isFinite() || qty <= 0.0) {
            return Result.failure(IllegalStateException("Quantity must be positive"))
        } else if (asset.type == AssetType.NFT && qty != 1.0) {
            return Result.failure(IllegalStateException("Quantity mismatch, must be 1 for this asset type"))
        }

        val price =
            priceOf(asset.id) ?: return Result.failure(IllegalStateException("Price of ${asset.name} not found"))

        val cost = qty * price.value
        val fee = cost * (feePercent / 100)
        val total = cost + fee

        if (account.cash < total) {
            return Result.failure(IllegalStateException("Not enough balance in account"))
        }

        account.cash -= total
        account.addHolding(asset, qty, total / qty)

        return Result.success(Unit)
    }

    fun sell(account: Account, asset: Asset, qty: Double): Result<Unit> {
        if (account.market != this) {
            return Result.failure(IllegalStateException("This account doesn't belong to this market"))
        } else if (listed[asset.id] == null) {
            return Result.failure(IllegalStateException("${asset.name} doesn't exists in this market"))
        } else if (!qty.isFinite() || qty <= 0.0) {
            return Result.failure(IllegalStateException("Quantity must be positive"))
        } else if (asset.type == AssetType.NFT && qty != 1.0) {
            return Result.failure(IllegalStateException("Quantity mismatch, must be 1 for this asset type"))
        }

        val holding = account.holdings[asset.id]
        if (holding == null || holding.quantity < qty) {
            return Result.failure(IllegalStateException("Not enough ${asset.name} in account"))
        }

        val price =
            priceOf(asset.id) ?: return Result.failure(IllegalStateException("Price of ${asset.name} not found"))

        val cost = qty * price.value
        val fee = cost * (feePercent / 100)
        val total = cost - fee

        account.removeHolding(asset, qty)
        account.cash += total

        return Result.success(Unit)
    }
}