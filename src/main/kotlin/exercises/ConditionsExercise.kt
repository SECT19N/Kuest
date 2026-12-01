package dev.section.kuest.exercises

fun main() {
    print("Enter a string: ")
    val input = readln()

    if (input == input.reversed()) {
        println("The string $input is a palindrome")
    } else {
        println("The string $input is not a palindrome")
    }
}