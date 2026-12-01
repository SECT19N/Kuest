package dev.section.kuest.exercises

import kotlin.math.pow

fun main() {
    print("Radius = ")
    val radius: Double = readln().toDouble()

    println("The volume of the sphere with a radius of 5.5 is ${0.75 * Math.PI * radius.pow(3.0)}")
}