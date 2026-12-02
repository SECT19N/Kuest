package dev.section.kuest.shapes

import kotlin.math.acos
import kotlin.math.pow
import kotlin.math.sqrt

class Triangle(
    val a: Double,
    val b: Double,
    val c: Double
) : Shape("Triangle") {
    init {
        println("$name created with [$a, $b, $c]")
    }

    override fun area(): Double {
        val s = perimeter() / 2.0

        return sqrt(s * ((s - a) * (s - b) * (s - c)))
    }

    override fun perimeter() = a + b + c

    fun angleA() = acos((b.pow(2) + c.pow(2) - a.pow(2)) / (2.0 * b * c)) * (180 / Math.PI)

    fun angleB() = acos((a.pow(2) + c.pow(2) - b.pow(2)) / (2.0 * a * c)) * (180 / Math.PI)

    fun angleC() = acos((a.pow(2) + b.pow(2) - c.pow(2)) / (2.0 * a * b)) * (180 / Math.PI)

    override fun toString(): String {
        return "$name (a=$a, b=$b, c=$c)"
    }
}