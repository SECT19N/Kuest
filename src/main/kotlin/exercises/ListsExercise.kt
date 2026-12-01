package dev.section.kuest.exercises

fun main() {
    print("Enter a number n > 1: ")
    val input: Long = readln().toLong()

    val myMutList = mutableListOf<Long>()

    // inclusive
    for (i in 0..input) {
        when (i) {
            0L -> myMutList.add(0)
            1L -> myMutList.add(1)
            else -> myMutList.add(myMutList[(i - 1).toInt()] + myMutList[(i - 2L).toInt()])
        }
    }

    println(myMutList)
    println("F($input) = ${myMutList[myMutList.lastIndex]}")
}