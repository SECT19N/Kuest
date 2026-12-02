package dev.section.kuest.shapes

class Rectangle(val width: Double, val height: Double) : Shape("Rectangle") {
    init {
        println("Created a $name with a size of [$width, $height]")
    }

    override fun area(): Double = width * height

    override fun perimeter(): Double = 2 * width + 2 * height

    fun isSquare(): Boolean = width == height

    override fun toString(): String {
        return "[$width, $height]"
    }
}