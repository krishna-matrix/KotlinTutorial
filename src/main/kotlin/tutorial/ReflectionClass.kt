package tutorial
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

//import kotlin.reflect.full.*

class UserF(val name:String, val age:Int)

class Calculate{
    fun add(a: Int, b: Int):Int{
        return a + b
    }
}

data class UserX(val name:String, val age:Int)

annotation class Developer(val name: String)

@Developer("ANW")
class App

fun toJson(obj:Any):String{
    val properties = obj::class.memberProperties
    val json = properties.joinToString (","){
        "\"${it.name}\":\"${it.getter.call(obj)}\""
    }
    return "{$json}"
}

@Target(AnnotationTarget.PROPERTY)
annotation class NotEmpty

data class UserA(
    @NotEmpty
    val username: String
)

fun validate(obj:Any){
    obj::class.memberProperties.forEach {
        if(it.findAnnotation<NotEmpty>() != null){
            val value = it.getter.call(obj)
            if((value as String).isEmpty()){
                println("${it.name} is empty")
            }
        }
    }
}

//Complete Practical Example

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Table(val name: String)

@Target(AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class Column(val name: String)

@Table("users")
data class MyTable(

    @Column("user_id")
    val id: Int,

    @Column("user_name")
    val name: String
)

fun main(){
//    val user = UserF("ANW", 23)
//    println(user.name)

//    val clazz = user::class
  //  println(clazz.simpleName)


    //Reading Properties Dynamically
//    clazz.memberProperties.forEach {
//        println(it.name)
//        println(it.getter.call(user))
//    }

    //Accessing Property by Name
//    val property = UserF::class.memberProperties.first{it.name =="name"}
//    println(property.get(user))

    val calculates = Calculate()

//    val memFun = calculates::class
//    memFun.memberFunctions.forEach {
//        println(it.name)
//    }

    //Calling Functions Dynamically
//    val function = Calculate::class
//        .memberFunctions.first{it.name=="add"}
//
//    val result = function.call(calculates,6,4)
//    println(result)

    //Constructor Reflection - Dynamically Creating Objects
//    val constructor = UserX::class.constructors.first()
//
//    val userX = constructor.call("ANW",35)    //  Dynamically Creating Objects
//
//    println(userX)

    //Accessing Annotations
//    val annotation = App::class.findAnnotation<Developer>()
//    println(annotation?.name)

    // Accessing Primary Constructor
//    val constructorA = UserX::class.primaryConstructor
//    println(constructorA)

    //    Dynamic JSON Serializer Example
//    This is a REAL reflection use-case.

//    val userK = UserX("ANW",45)
//    println(toJson(userK))

    //Validation Framework

//    val userA = UserA("")
//   validate(userA)

    val myTable = MyTable::class        //Getting Class Reference Using ::class

    val table = myTable.findAnnotation<Table>()

    println("Table: ${table?.name}")

    myTable.memberProperties.forEach {

        val column = it.findAnnotation<Column>()

        println("${it.name} -> ${column?.name}")
    }
}