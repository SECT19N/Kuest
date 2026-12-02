package dev.section.kuest.shapes

abstract class Shape(var name: String) {
    init {
        println("Shape super class!")
    }

    abstract fun area(): Double

    abstract fun perimeter(): Double

    fun changeName(newName: String) {
        name = newName
    }
}