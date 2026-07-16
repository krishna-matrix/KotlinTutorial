package tutorial

const val PI = 3.14
fun main() {
    var mark = 9.2  //Variable declared with initialization
    println("I got $mark CGPA in 10")

    println("I have scored best in class 10 with $mark CGPA")
    mark = 9.0
    println("After some correction my CGPA reduced to $mark")

    val final_mark: Long  //Variable declared without initialization

    println("My result is coming")
    final_mark = 899999999088

    println(final_mark)

    val name ="John"
    println("My name is $name")
    var num : Int = 5   //Explicitly declare a variable’s type
    println(num)

    num = 8

    println(num)

    val num2: Long = num.toLong()
    println(num2)

    val data = "My num is $num"
    println(data)
    println(data.replace("Is", "was", true))

    val score = arrayOf(5,4,3,6,7,8,9)
    println(score[6])
    println(PI)


}