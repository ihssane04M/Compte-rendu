package Tp11

fun main() {
    val isPair: (Int) -> Boolean = { it % 2 == 0 }

    val numbersToTest = listOf(1, 2, 3, 4, 5)
    for (number in numbersToTest) {
        println("$number est ${if (isPair(number)) "pair" else "impair"}")
    }
}
