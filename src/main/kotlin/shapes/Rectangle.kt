package dev.section.kuest.shapes

class Rectangle(val width: Double, val height: Double) {
    init {
        println("Created a rectangle with a size of [$width, $height]")
    }

    fun area(): Double = width * height

    fun perimeter(): Double = 2 * width + 2 * height

    fun isSquare(): Boolean = width == height

    override fun toString(): String {
        return "[$width, $height]"
    }
}