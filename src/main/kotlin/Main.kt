package dev.section.kuest

import dev.section.kuest.shapes.Circle
import dev.section.kuest.shapes.Rectangle

fun main() {
    val rect = Rectangle(3.0, 9.0)

    println("Area of ${rect.name} is ${rect.area()}, and perimeter is ${rect.perimeter()}")
    println("Rectangle is ${if (rect.isSquare()) "a square!" else "not a square!"}")

    val circle = Circle(9.0)

    println("Area of $circle is ${circle.area()}, and perimeter is ${circle.perimeter()}")
}
