package tutorial

fun main(){
    //ARITHMETIC OPERATORS
    val a = 8
    val b = 3
    val c = a+b     //Addition
    println(c)
    val d = a-b     //Subtraction
    println(d)
    val e = a*b     //Multiplication
    println(e)
    val f = a/b     //Division
    println(f)
    val g = a % b   //Remainder
    println(g)

    //ASSIGNMENT OPERATORS
    var x = 5
    println(x)
    x += 2      // x = x + 2
    println(x)
    x -= 3      // x = x -3
    println(x)
    x *= 4      // x = x * 4
    println(x)
    x /= 3      // x = x/3
    println(x)
    x %= 3      // x = x%3
    println(x)

    //UNARY OPERATORS (Prefix and Postfix)

    var t = 5
    val unaryPlus = +t
    println(unaryPlus)

    val unaryMinus = -t
    println(unaryMinus)
    val preIncrement = ++t
    println(preIncrement)

    val preDecrement = --t
    println(preDecrement)

   val postIncrement = t++      // t++ , t = 5 , t = 6
    println(postIncrement)
    println(t)

    val postDecrement = t--      // t++ , t = 5 , t = 4
    println(postDecrement)
    println(t)

        //COMPARISON OPERATORS (Relational)

    val y = 3

    val z = 3
    println(y<z)
    println(y>z)
    println(y<=z)
    println(y>=z)

    // EQUALITY OPERATORS
    println(y == z)

    //Referential Equality (memory address-based)

    val array = arrayOf("Data", "CS")
    val array1 = arrayOf("Data", "CS")
    val array3 = array
    println(array === array3)

    //RANGE OPERATORS

    val range = 1..5
    val downToRange = 10 downTo 1
    val untilRange = 1 until 5
    val stepRange = 1..10 step 2
    val char = 'a'..'z'
    val char2 = 'z' downTo 'm'
    for(i in char2){
        print("$i ")
    }

    //LOGICAL OPERATORS
    //true, false AND, OR, NOT

    val isTrue = true
    val isFalse = false
    println(isTrue)
    println(isFalse)

    val age = 45
    val salary = 50000
    val family = false
    val homeLoan = false
    if (age>40){
        if(salary >40000){
            if (homeLoan == false){
                println("You can get loan")
            }
        }
    }
    if (age>40 && salary>40000 && homeLoan == false){
        println("You can get loan")
    }else{
       println("You cannot get loan")
    }

    if (homeLoan != false || family != false){
        println("You can get loan")
    }else{
        println("You cannot get loan")
    }

    println(!family)

    val highSchool = true
    val adharCard = false
    val inter = false
    val graduation = true
    if(highSchool && inter && graduation){
        println("Your document verification is successfully complete.")
    }else{
        println("Document verification failed")
    }

    if(highSchool || adharCard){
        println("Your DOB verification is successfully complete.")
    }else{
        println("DOB verification failed")
    }
//Logical AND - && , Logical OR - || , Bitwise AND - and, Bitwise OR - or

        if(highSchool or printMe()){
        println("Your DOB verification is successfully complete.")
    }else{
        println("DOB verification failed")
    }

    //TYPE CHECKING AND CASTING OPERATORS

    val az: Any = "String value"
    val isString = az is Int
    println(isString)

    val a3 = az as String
    print(a3)

    //INDEXED ACCESS OPERATORS || NULL SAFETY OPERATORS
}

fun printMe(): Boolean{
    println("Inside PrintME")
    return false
}