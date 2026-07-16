package tutorial

fun stringUppercase(text: String): String {
    return text.uppercase()
}

// Higher Order Function
fun ASCII(x: Char, converter: (Char) -> Int) {
    val result = converter(x)
    println("ASCII value for $x is $result")
}

fun addFive(AddValue: (Int) -> Int): Int {
    val result = AddValue(5)
    return result
}

fun convertTemperature(str: String): (Double) -> Double {
    if (str == "CtoF") {
        return { it * 1.8 + 32 }
    } else if (str == "FtoC") {
        return { it * 2.204623 }
    } else if (str == "CtoK") {
        return { it + 273.5 }
    } else {
        return { it }
    }
}

typealias IntSum = (Int, Int) -> Int

fun main() {
    val addInt = { x: Int, y: Int -> x + y + 5 }

//    println(addInt.invoke(2,8))
//    println(addInt(3,8))

    val upperCaseConverter = { text: String -> text.uppercase() }

//    println(stringUppercase("kotlin"))
//    println(upperCaseConverter("Android"))

    val add: (Int, Int) -> Int = { x: Int, y: Int -> x + y }

//    println(add(4,5))

    val greetings: () -> String = { "Welcome to Kotlin" }     //lambda with no parameter and a string value return
//    println(greetings.invoke())
//    println(greetings())

//    val addNine :(Int) -> Int  = {x:Int ->x+9}
//    val addNine :(Int) -> Int  = {x ->x+9}
    val addNine: (Int) -> Int = { it * 9 }

//    println(addNine(10))

    val myLambda: (Int, Int) -> Unit = { x, y -> x * y }
//    println(myLambda.invoke(3,4))
//    println(myLambda(7,4))

    //higher order function
//    ASCII('A',{it.code})
//    ASCII('a'){it.code}

//    println(addFive({ it * 7 }))
//    println(addFive { it * 2 })

  val ctoK =  convertTemperature("CtoK")(23.0)
//    println(ctoK)

//Typealias
    val dConversion : IntSum = { x, y -> x + y }
    println(dConversion(7,8))
}