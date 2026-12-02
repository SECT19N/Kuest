package dev.section.kuest.exercises

import dev.section.kuest.shapes.Triangle

fun main() {
    val tri = Triangle(3.0, 4.0, 5.0)

    println("Triangle area is ${tri.area()}")
    println("Triangle perimeter is ${tri.perimeter()}")

    println("angle A: ${tri.angleA()}")
    println("angle B: ${tri.angleB()}")
    println("angle C: ${tri.angleC()}")
}