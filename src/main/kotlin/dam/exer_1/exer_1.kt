package dam.exer_1

/*
Create and initialize an integer array with the first 50 perfect squares (1^2, 2^2,3^2, ..., 50^2) dynamically.
 */

//a) Using IntArray constructor
fun exer1_A() {
     val array = IntArray(50,{ i -> (i+1) * (i+1)})
     for (i in array) {
          println(i)
     }
}

//b) Using a range and map();
fun exer1_B() {
     val array = IntArray(51) {i -> i}
     for (i in 1..50) {
          val new = array.map {i * i}
          println(new[i])
     }
}

//c) Using Array with constructor;
fun exer1_C() {
     val array = Array(50) {i -> ((i+1)*(i+1))}
     for (i in array) {
          println(i)
     }
}

fun main(){
     exer1_A()
     //exer1_B()
     //exer1_C()
}