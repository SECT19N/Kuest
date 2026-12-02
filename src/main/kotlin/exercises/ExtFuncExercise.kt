package dev.section.kuest.exercises

fun main() {
    val myArr = arrayOf(1, 2, 3, 4, 5, 6)

    println("The product of ${myArr.contentToString()} is ${myArr.product()}")
}

fun Array<Int>.product(): Int {
    var result = 1

    for (i in this.indices) {
        result *= this[i]
    }

    return result
}