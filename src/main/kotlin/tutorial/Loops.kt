package tutorial

fun main() {
    val num = 2
    println(num * 1)
    println(num * 2)
    println(num * 3)
    println(num * 4)
    println(num * 5)
    println(num * 6)
    println(num * 7)
    println(num * 8)
    println(num * 9)
    println(num * 10)

    //For while
    var i = 10        //Initialization
    while (i > 0) {       //condition
        println(num * i)
        i--             //Iteration
    }
    var isTrue = true
    while (isTrue) {
        print("Enter your age or enter 0 to exit: ")
        val age = readln().toInt()
        if (age == 0) {
            isTrue = false
        }
        if (age > 18) {
            println("You can Vote")
        } else {
            println("Wait for ${18 - age} years")
        }
    }
    val num2 = 2

    for (i in 1..10) {
        println(num2 * i)
    }

    for (i in 1 until 10) {
        println(num2 * i)
    }

    for (i in 10 downTo 1) {
        println(num2 * i)
    }

    for (i in 1..10 step 3) {
        println(i)
    }

    val fruits = arrayOf("Apple", "Orange", "Grapes", "Banana")
    for (item in fruits) {
        println(item)
    }

    for ((index, item) in fruits.withIndex()) {
        println("$index index has $item")
    }
//For, While -> Entry Control Loop
    // Do - while -> Exit Control loop

    var num3 = 0
    do {
        println(num3)
        num3--
    } while (num3 > 1)

    //return, break, continue

    for (i in 1..10) {
        if (i > 5) {
            break
        }
        println(i)
    }

    for (i in 1..10) {
        if (i == 5) {
            continue
        }
        println(i)
    }
    //Nested Loop
    outerLoop@ for (i in 1..3) {
        for (j in 1..3) {
            if (j == 2) {
                println("Breaking Both Loop")
                break@outerLoop
            }
            println("i= $i, j = $j")
        }
    }

    outerLoop@ for (i in 1..3) {
        for (j in 1..3) {
            if (j == 2) {
                println("Continuing Both Loop")
                continue@outerLoop
            }
            println("i= $i, j = $j")
        }
    }
    println("Out of Loop")


}