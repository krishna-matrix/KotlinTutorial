package tutorial

//fun main() {
//    val a = 10
//    val b = 20
//
//    val sum = addition(a, b)
//
//    println(sum)
//}
//
//fun addition(x: Int, y: Int): Int {
//    val result = x + y
//    return result
//}

//fun main() {
//
//    var total = 0
//
//    for (i in 1..5) {
//        total += i
//    }
//
//    println(total)
//}

//data class ClassStudent(
//    val name: String,
//    val age: Int,
//    val marks: Int
//)
//
//fun main() {
//
//    val student = ClassStudent("John", 22, 90)
//
//    println(student)
//
//}

fun main() {
    println("Program Started")

    val finalPrice = calculatePrice()

    println("Final Price = $finalPrice")
}

fun calculatePrice(): Int {
    val price = 1000
    val tax = calculateTax(price)

    return price + tax
}

fun calculateTax(price: Int): Int {

    val tax = price * 18 / 100
    return tax
}