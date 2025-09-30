package Tp11

class NegativeNumberException(message: String) : Exception(message)

fun convertToInt(input: String): Int {
    return try {
        val number = input.toInt()
        if (number < 0) throw NegativeNumberException("Le nombre ne doit pas être négatif.")
        number
    } catch (e: NumberFormatException) {
        println("Erreur : Format de nombre invalide.")
        0
    } catch (e: NegativeNumberException) {
        println("Erreur : ${e.message}")
        0
    }
}
fun main() {
    println("Entrez un nombre : ")
    val input = readLine() ?: ""

    val result = convertToInt(input)

    println("Résultat : $result")
}
