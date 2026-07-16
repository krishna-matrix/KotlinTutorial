package tutorial

class Alpha {
    val name = null
    fun result() {
        println(4)
    }

    //Basic Exception Handling
    fun convert(num: String) {
        try {
            val integer = num.toInt()
            println(integer)
        } catch (e: Exception) {
            println(e)
          //  e.printStackTrace()
          //  println(e.message)
//            println(e.cause)
//            println(e.localizedMessage)
//
//            println(e.stackTraceToString())
//            println(e.toString())
//            println(e.suppressedExceptions)
        } finally {
            println("Conversion complete.")
        }

    }

    fun divide(a: Int, b: Int) {
        try {
            println(a / b)
        } catch (e: ArithmeticException) {
            println("Cannot divide by 0")
        } catch (e: Exception) {
            println("Cannot divide by 0: $e")
        } finally {
            println("Division Complete")
        }

    }

    //Throwing Exceptions
    fun checkEligibility(age: Int) {
        if (age <= 0) throw IllegalArgumentException("Age should be greater than 0")
        else if (age > 18) {
            println("You can cast vote")
        } else {
            println("You can't vote")
        }
    }

    //Throw exceptions with precondition functions
    fun checkEligibilityTest(age: Int) {
        //Checks user input validity
        require(age > 0) { "Age should be greater than 0" } //Throws IllegalArgumentException if false.
        if (age > 18) {
            println("You can cast vote")
        } else {
            println("You can't vote")
        }
    }

    val internet = false
    fun sendMsg(msg: String) {
        //Checks object or variable state validity
        check(internet) { "Internet Disconnected: Msg Failed." } //Throws IllegalStateException for invalid
        println("Msg send: $msg")
    }

    fun getUserRole(id:Int):String{
        return when (id) {
            1 -> "Admin"
            2 -> "User"
            //Indicates an illegal state or condition
            else -> error("Undefined User role")        //Throws IllegalStateException for unreachable code.
        }
    }

    fun typeChecker(a:Any){
        if (a is String){
            println(a)
        }
        else if (a is Int){
            println(a)
        }else throw IllegalArgumentException("Unknown Type")
    }
}


//Custom Exceptions

class MyException(val code:Int,val msg:String): Exception("$code: $msg")

fun checkAge(father:Int, son : Int){
    if(father<son){
        throw MyException(400,"Father age must not be less than son age")
    }else{
        println("Everything is good")
    }
}

fun main() {
    val alpha = Alpha()
//    alpha = null
//    alpha!!.result()

    alpha.convert("f")
//    alpha.divide(8,2)
//val name = alpha.name ?: throw IllegalArgumentException("Name is Missing!")
//    println(name)
    //   alpha.checkEligibility(-1)
//    alpha.checkEligibilityTest(23)
//    alpha.sendMsg("Hi How are you?")
//   val role= alpha.getUserRole(3)
//    println(role)

    //Safe cast
//    val a : Any = 23
//    val aInt: Int? = a as? Int
//    val aString: String? = a as? String
//    println(aInt)
//    println(aString)
//    alpha.typeChecker(3.2)
//    try {
//        checkAge(4,23)
//    }catch (e: MyException){
//        println(e.code)
//        println(e.msg)
//        println(e.message)
//    }

}