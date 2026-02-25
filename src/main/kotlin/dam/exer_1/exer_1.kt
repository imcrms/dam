package dam.exer_1

import kotlin.IntArray

fun exer1_A() {
     val array = IntArray(50) {i -> (i+1)*(i+1)}
     for (i in array) {
          println(i)
     }
}

fun exer1_B() {
     val array = IntArray(51) {i -> i}
     for (i in 1..50) {
          val new = array.map {i * i}
          println(new[i])
     }
}

fun exer1_C() {
     val array = Array(50) {i -> ((i+1)*(i+1)).toString()}
     for (i in array) {
          println(i)
     }
}
fun main(){
     exer1_C()
}