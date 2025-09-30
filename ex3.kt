package Tp11

fun main() {
    val numbers = listOf(10, 20, 30, 40, 50, 60)
    val somme = numbers.fold(0) { total, number -> total + number }
    println("Somme: $somme")
}
