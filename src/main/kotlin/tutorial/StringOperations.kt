package tutorial

fun main() {
    val name = "Kotlin"

    val multiLineString = """This is multiline String
        >We are learning kotlin
        >We will learn Android very soon
    """.trimMargin(">")

    println(name)
    println(multiLineString)

    val data = "My name is $name"
    val expression = "Length of my name is ${name.length}"

    println(expression)

    val length = name.length
    println(length)
    println(name[1])

    val first = "Kotlin"
    val second = " is Fun"
    val third = first + second + " And I am enjoying it"
    println(third)

    val part = third.substring(7)
    println(part)
    println(second.trim())
    println(first.uppercase())
    println(first.lowercase())

    val newString = "The Quick brown fox jump over the lazy dog"
    println(newString.contains("cat"))
    println(newString.startsWith("That"))
    println(newString.endsWith("Dog", true))
    println(newString.indexOf("o"))
    println(newString.replace("dog","cat",true))

    val fruits = "apple, banana, cherry, grapes"
    val list = fruits.split(",")
    println(list)
    println(list.joinToString())

    val name1 = "Kotlin"
    val name2 = "kotlin"
    val isEqual = name1 == name2
    println(isEqual)
    println(name1.equals(name2, true))
}