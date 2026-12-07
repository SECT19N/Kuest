package dev.section.kuest.concord

import dev.section.kuest.concord.market.Market
import dev.section.kuest.concord.model.*
import kotlin.time.Clock

private fun step(label: String, result: Result<Unit>) {
    val outcome = result.fold(
        onSuccess = { "OK" },
        onFailure = { "FAILED (${it.message})" },
    )
    println("  $label -> $outcome")
}

private fun show(title: String, user: User, account: Account) {
    println("[$title]")
    println("  bank: ${user.bank}, account cash: ${account.cash}")
    if (account.holdings.isEmpty()) {
        println("  holdings: none")
    } else {
        account.holdings.values.forEach {
            println("  holding: ${it.asset.describe()} x${it.quantity} @ avg ${it.avgBuyPrice}")
        }
    }
}

fun main() {
    val me = User("section4617", "Section", false)

    val euroDollars: Asset = Coin("eusd", "EuroDollars", 1.0, "EUSD", 0.0)
    val usdt: Asset = Coin("usdt", "USD Tether", 1.0, "USDT", 0.0)
    val dragon: Asset = Nft("nft-dragon-7", "Ember Dragon", 250.0, "Drakes", "7", Rarity.LEGENDARY)
    val unlisted: Asset = Coin("doge", "Dogecoin", 0.1, "DOGE", 0.8)

    val okx = Market("OKX", 0.5, setOf(AssetType.COIN, AssetType.NFT)).also {
        it.list(euroDollars)
        it.list(usdt)
        it.list(dragon)
    }
    val coinsOnly = Market("CoinsOnly", 0.1, setOf(AssetType.COIN))

    println("== Listing rules ==")
    runCatching { coinsOnly.list(dragon) }.onFailure { println("  NFT on coins-only market -> ${it.message}") }
    runCatching { okx.list(usdt) }.onFailure { println("  duplicate listing -> ${it.message}") }

    val myOkx = okx.openAccount(me, 0.0)
    val myCoinsOnly = coinsOnly.openAccount(me, 0.0)

    me.depositCash(10_000.0)
    println("\n== Funding ==")
    step("deposit 5000 into OKX", myOkx.deposit(5_000.0))
    step("deposit 50000 (more than the bank has)", myOkx.deposit(50_000.0))
    step("deposit -10 (invalid)", myOkx.deposit(-10.0))
    show("after funding", me, myOkx)

    println("\n== Buying ==")
    step("buy 1000 USDT", okx.buy(myOkx, usdt, 1_000.0))
    step("buy 500 EUSD", okx.buy(myOkx, euroDollars, 500.0))
    step("buy the Ember Dragon NFT", okx.buy(myOkx, dragon, 1.0))
    step("buy 2 of an NFT (must be 1)", okx.buy(myOkx, dragon, 2.0))
    step("buy 0 USDT", okx.buy(myOkx, usdt, 0.0))
    step("buy NaN USDT", okx.buy(myOkx, usdt, Double.NaN))
    step("buy an unlisted coin", okx.buy(myOkx, unlisted, 10.0))
    step("buy 1,000,000 USDT (can't afford)", okx.buy(myOkx, usdt, 1_000_000.0))
    step("buy using an account from another market", coinsOnly.buy(myOkx, usdt, 1.0))
    show("after buying", me, myOkx)

    println("\n== Price update ==")
    okx.onPrice(Price(usdt.id, okx.name, 1.2, Clock.System.now()))
    println("  USDT price on OKX is now ${okx.priceOf(usdt.id)?.value}")

    println("\n== Selling ==")
    step("sell 400 USDT (partial)", okx.sell(myOkx, usdt, 400.0))
    step("sell 5000 USDT (more than owned)", okx.sell(myOkx, usdt, 5_000.0))
    step("sell the Ember Dragon NFT", okx.sell(myOkx, dragon, 1.0))
    step("sell the Ember Dragon NFT again (no longer owned)", okx.sell(myOkx, dragon, 1.0))
    step("sell an unlisted coin", okx.sell(myOkx, unlisted, 1.0))
    step("sell with a negative quantity", okx.sell(myOkx, usdt, -1.0))
    step("sell all remaining USDT", okx.sell(myOkx, usdt, 600.0))
    show("after selling", me, myOkx)

    println("\n== Withdrawing ==")
    step("withdraw 100000 (more than the account has)", myOkx.withdraw(100_000.0))
    step("withdraw 1000", myOkx.withdraw(1_000.0))
    show("final OKX", me, myOkx)
    show("untouched CoinsOnly account", me, myCoinsOnly)
}
