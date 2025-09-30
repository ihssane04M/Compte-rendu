package Tp11

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

fun main() {
    val addition = calculate(a = 7, b = 3) { x, y -> x + y }
    val soustraction = calculate(a = 7, b = 3) { x, y -> x - y }
    val multiplication = calculate(a = 7, b = 3) { x, y -> x * y }

    println("Addition: $addition")
    println("Soustraction: $soustraction")
    println("Multiplication: $multiplication")
}
