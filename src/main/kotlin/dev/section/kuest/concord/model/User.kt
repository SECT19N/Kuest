package dev.section.kuest.concord.model

class User(
    val id: String,
    val name: String,
    val isBot: Boolean = true,
) {
    var bank: Double = 0.0
    val accounts = mutableMapOf<String, Account>()

    fun depositCash(amount: Double) {
        bank += amount
    }

    fun withdrawCash(amount: Double) {
        bank -= amount
    }
}
