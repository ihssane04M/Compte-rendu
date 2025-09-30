package Tp11

fun main() {
    val randomNumbers = List(10) { (1..20).random() }

    val pairs = randomNumbers.filter { it % 2 == 0 }
    val impairs = randomNumbers.filter { it % 2 != 0 }
    val sup10 = randomNumbers.filter { it > 10 }

    println("Nombres générés: $randomNumbers")
    println("Pairs: $pairs")
    println("Impairs: $impairs")
    println("Supérieurs à 10: $sup10")
}
