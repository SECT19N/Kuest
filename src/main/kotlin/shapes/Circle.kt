package dev.section.kuest.shapes

import kotlin.math.pow

class Circle(val radius: Double) : Shape("Circle") {
    init {
        println("Created a $name with a radius of $radius")
    }

    override fun area(): Double = radius.pow(2) * Math.PI

    override fun perimeter(): Double = 2 * radius * Math.PI

    override fun toString(): String {
        return radius.toString()
    }
}