package tutorial

object AppLogger{
    private var logCount = 0
    fun log(msg:String){
        logCount++
        println("[$logCount] LOG $msg")
    }
}

class Employee(val name:String){
    val id:Int = nextId++

    companion object{
        var nextId = 1

        fun printCompanyInfo(){
            println("Working at : TechNova Inc")
        }
    }
}

//Data Object
data object AppConfig{
    var appName = "My Application"
    var version = "2.3.3"
}

fun main(){
//    AppLogger.log("login")
//    AppLogger.log("App Started")
//    AppLogger.log("User clicked")

//    val employee1 = Employee("John")
//    val employee2 = Employee("Alina")
//    val employee3 = Employee("Alex")
//
//    println("${employee1.name} has id ${employee1.id}")
//    println("${employee2.name} has id ${employee2.id}")
//    println("${employee3.name} has id ${employee3.id}")
//
//    Employee.printCompanyInfo()

    // Object expressions:
//    val startingPoint = object {
//        val x = 2
//        val y = 9
//    }
//
//    println(startingPoint.x)
//    println(startingPoint.y)

    println(AppConfig.appName)
    println(AppConfig.version)
}