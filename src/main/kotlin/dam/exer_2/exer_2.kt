package dam.exer_2
import java.util.Scanner

val scanner = Scanner(System.`in`)

fun main(){
    println("------------------------- Calculadora -------------------------")
    println("Digite o número correspondente à operação que pretende realizar")
    println("1 : Adição")
    println("2 : Subtração")
    println("3 : Multiplicação")
    println("4 : Divisão")
    println("5 : Operador Booleano AND")
    println("6 : Operador Booleano OR")
    println("7 : Operador Booleano NOT")

    val choice = scanner.next()

    when (choice) {
        "1" -> addition()
        "2" -> subtraction()

    }
}

fun addition() {
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a + b
    println("A soma de " + a + " com " + b + " é " + result)
}

fun subtraction(){
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a - b
    println("A subtração de " + b + " de " + a + " é " + result)
}

fun multiplication (a: Double, b: Double): Double  {
    return a * b
}

fun division (a: Double, b: Double): Double {
    return a / b
}

fun andOperator (a: Boolean, b: Boolean): Boolean {
    return a && b
}

fun or0perator (a: Boolean, b: Boolean): Boolean {
    return a || b
}

fun notOperator (a: Boolean): Boolean {
    return !a
}