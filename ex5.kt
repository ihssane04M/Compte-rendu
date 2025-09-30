package Tp11

fun divide(dividend: Int, divisor: Int): Int {
    return try {
        dividend / divisor
    } catch (e: ArithmeticException) {
        println("Erreur : Division par zéro")
        0
    }
}

fun main() {
    println(divide(10, 2))
    println(divide(10, 0))
}
