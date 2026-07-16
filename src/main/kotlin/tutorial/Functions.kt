package tutorial

fun main() {
    val name = "Adam"
    val age = 34
    val name2 = "Alex"
    val age2 = 36
    greeting(name, age)
    greeting(name2, age2)

    val a = 4
    val b = 5
    val result = add(a,b)      //arguments
    println(result)

    val x = 16
    val y = 9
    val z = max(x,y)
    println(z)

    val msg = "Hi, How are you?"
    sendMsg(msg, true)

}

fun sendMsg(msg: String,send: Boolean, network: Boolean = true) {
    if(send && network){
        println("Msg send: $msg")
    }else{
        println("Msg scheduled")
    }
}

fun max2(x: Int, y: Int) : Int{
    val max = if(x>y) x else y
    return max
}
//Functions with single-expression bodies
fun max(x: Int, y: Int) : Int = if(x>y) x else y



fun add(num1: Int,  num3:Int, num2: Int = 3):Int {        //parameters
    val result = num1 + num2
//    val b ="ddd"
    return result
}
fun greeting(user: String, userAge: Int) {
    println("Hi $user, Welcome to ANW")
    println("$user age is $userAge")
}