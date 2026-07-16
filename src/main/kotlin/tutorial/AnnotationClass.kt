//@file:Suppress("UNCHECKED_CAST")
package tutorial

//annotation class Author(val name: String)
//
//@Author("ANW")
//class MyClass
//
//annotation class Info(
//    val name: String,
//    val version:Int,
//    val author: String
//)
//
//@Info("Calculator",2,"ANW")
//class Calculators

//annotation class Config(
//    val timeout:Int = 30
//)
//
//@Config
//class API
//
//@Config(20)
//class API2

//@Target(AnnotationTarget.CLASS)
//annotation class Entity
//
//@Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION)
//annotation class Debug
//
//
//class Data{
//    @Debug
//    fun printData(){
//        println("Data")
//    }
//}

//@Retention(AnnotationRetention.RUNTIME)
//annotation class RuntimeInfo
//
//@Repeatable
//annotation class Tag(val value:String)
//
//@Tag("Fast")
//@Tag("Secure")
//class API2

//annotation class Example
//
//class UserA(
//    @get:Example
//    @field:Example
//    var name : String
//)

//@Deprecated("Use newMethod instead",
//    replaceWith = ReplaceWith("newMethod()"))
//fun oldMethod(){
//    println("oldMethod")
//}
//
//fun newMethod(){
//    println("newMethod")
//}

//@MustBeDocumented
//annotation class Important

fun main(){
    println("Annotation Class")
//    newMethod()
}