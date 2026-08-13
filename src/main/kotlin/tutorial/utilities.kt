package tutorial

import java.io.File

//runCatching
//fun main(){
//    val results = runCatching { "a".toInt() }.getOrElse { 0 }
//    println(results)
//
//    val failure = runCatching { "a".toInt() }.onFailure {
//        println("Failed ${it.message}")
//    }
//    println(failure)
//val div = runCatching { 10/2 }
//
//    div.onSuccess { println("Pass div $it") }
//        .onFailure { println("Failed ${it.message}") }
//
//
//    println(div)
//}

//use Function

//fun main(){
//    val file = File("test.txt")
//
//   // file.writeText("Hi ANW, How are you?")
//
//    val content = file.bufferedReader().use{
//        it.readText()
//    }
//
//    println(content)
//}

//repeat

//fun main(){
//    repeat(3){
//        println("Number : $it")
//    }
//
//    repeat(6){
//        println("ANW")
//    }
//}

//lazy

class DatabaseConnection{
    init {
        println("Database connection is created")
    }

    fun query()= "Data fetched from DB"
}

fun main(){

    val connection : DatabaseConnection by lazy{
        DatabaseConnection()
    }

//val database = DatabaseConnection()

   println(connection.query())

    println(connection.query())
}