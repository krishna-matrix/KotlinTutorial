package tutorial

fun main() {
    val a = 15
    val b = 6

    val c = 5.4
    val d = 8.2

//    println(add(a,b))
//    println(add(c,d))
    println(display("Kotlin"))
    println(display(4))
    println(display(4,"ANW"))
}

fun display(data: String) {
    println("User entered a string = $data")
}

fun display(data: Int) {
    println("User entered a Integer = $data")
}

fun display(data: Int, data2: String) {
    println("User entered a Integer and a string = $data , $data2")
}

//fun add(num1: Int, num2: Int): Int{
//    return num1+num2
//}
//
//fun add(num1: Int, num2: Double): Double{
//    val b = num1 + num2
//    return b.toDouble()
//}
//
//fun add(num1: Int, num2: String): Double{
//    val b = num1
//    return b.toDouble()
//}
//
//fun add(num2: String, num1: Int): Double{
//    val b = num1
//    return b.toDouble()
//}
//
//fun add(num1: Double, num2: Double): Double{
//    return num1+num2
//}