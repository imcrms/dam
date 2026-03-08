package dam.exer_2
import java.util.Scanner

val scanner = Scanner(System.`in`)

/*
Create a console-based calculator that allows users to perform various operations.

Your implementation should incorporate the following Kotlin features:
    1. The when expression for handling different operations.
    2. Exceptions to handle potential errors (e.g., division by zero, invalid input).
    3. String templates and string formatting for a clear and structured output.

Your calculator should support the following:
    1. Basic arithmetic operations: Addition, subtraction, multiplication, and division.
    2. Boolean operators: AND (&&), OR (||), NOT (!).
    3. Bitwise shift operators: Left shift (shl), right shift (shr).
    4. Show the results in decimal, hexadecimal, and boolean.
 */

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
    println("8 : Left shift")
    println("9 : Right shift")

    val choice = scanner.next()

    when (choice) {
        "1" -> addition()
        "2" -> subtraction()
        "3" -> multiplication()
        "4" -> division()
        "5" -> andOperator()
        "6" -> orOperator()
        "7" -> notOperator()
        "8" -> leftShift()
        "9" -> rightShift()
    }
}

fun addition() {
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a + b
    println("A soma de $a com $b é:")
    println(showResults(result))
}

fun subtraction(){
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a - b
    println("A subtração de $b de $a é:")
    println(showResults(result))
}

fun multiplication() {
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a * b
    println("A multiplicação de $a por $b é:")
    println(showResults(result))
}

fun division () {
    println("Digite, um de cada vez, os dois números")
    val a = scanner.next().toDouble()
    val b = scanner.next().toDouble()
    val result = a / b
    println("A divisão de $a por $b é:")
    println(showResults(result))
}

fun andOperator () {
    println("Digite, um de cada vez, os dois valores booleanos (true/false)")
    val a = scanner.next().toBoolean()
    val b = scanner.next().toBoolean()
    val result = a && b
    println("O resultado da operação AND entre $a e $b é $result")
}

fun orOperator () {
    println("Digite, um de cada vez, os dois valores booleanos (true/false)")
    val a = scanner.next().toBoolean()
    val b = scanner.next().toBoolean()
    val result = a || b
    println("O resultado da operação OR entre $a e $b é $result")
}

fun notOperator (){
    println("Digite o valor booleano (true/false)")
    val a = scanner.next().toBoolean()
    val result = !a
    println("O resultado da operação NOT aplicada a $a é $result")
}

fun leftShift() {
    println("Digite, um de cada vez, o número e a quantidade de bits que pretende left shift")
    val a = scanner.next().toInt()
    val b = scanner.next().toInt()
    val result = a shl b
    println("O resultado da operação left shift de $b bits aplicada a $a é $result")
}

fun rightShift() {
    println("Digite, um de cada vez, o número e a quantidade de bits que pretende right shift")
    val a = scanner.next().toInt()
    val b = scanner.next().toInt()
    val result = a shr b
    println("O resultado da operação right shift de $b bits aplicada a $a é $result")
}

fun showResults(number: Double) {
    // caso o número seja inteiro (sem casas decimais)
    if (number % 1 == 0.0) {
        val numberInt = number.toInt()
        println("Em decimal: $numberInt")
        println("Em hexadecimal: 0x${numberInt.toString(16).uppercase()}")
    }
    //caso o número tenha casas decimais
    else {
        println("Em decimal: %.2f".format(number))
    }

}