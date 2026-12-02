package dev.section.kuest.shapes

import kotlin.math.pow

class Circle(val radius: Double) {
    init {
        println("Created a circle with a radius of $radius")
    }

    fun area(): Double = radius.pow(2) * Math.PI

    fun perimeter(): Double = 2 * radius * Math.PI

    override fun toString(): String {
        return radius.toString()
    }
}