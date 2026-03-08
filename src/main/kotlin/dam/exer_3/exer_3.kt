package dam.exer_3
/*
A ball is dropped from a height of 100 meters. Each time it bounces, it reaches 60% of its previous height.
Write a program using generateSequence to:
    - Model the bounce heights;
    - Filter to keep only bounces that reach at least 1 meter high;
    - Take the first 15 qualifying bounces, convert to a list, and print the heights rounded to 2 decimal places.
    - Print the sequence.
 */

fun main() {
    val heights = generateSequence (100.0) { it * 0.6}

    val heightsFiltered = heights.filter { it >= 1}

    val first15 = heightsFiltered.take(15).toList()

    println("Primeiras 15 bounces que atingem pelo menos um metro de altura: ")
    for (height in first15) {
        println("%.2f".format(height))
    }

    println("Sequência completa das alturas modeladas: ")
    for (height in heights) {
        println("%.2f".format(height))
    }
}