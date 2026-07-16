package tutorial

class Animal{
    var name :String
    var age : Int
    constructor(name: String, age: Int) {
        this.name = name
        this.age = age
    }
}

class Student(science: Int,math: Int, hindi : Int, english : Int, sst : Int){
    var totalMarks: Int = 0     //member properties or instance variables
    var percentage: Double = 0.0

    val science1 = science
    val math1 = math
    val hindi1= hindi
    val english1 =english
    val sst1 =sst
    var computer:Int=0

    constructor(science: Int,math: Int, hindi : Int, english : Int, sst : Int, computer:Int):this(science,math,hindi,english,sst){
       this.computer =computer
        println("Inside secondary constructor")
    }
    //init and lateinit
  lateinit var name:String

    fun setName(){
        name = "Kotlin"
    }
init{
    println("Object Created")
}
    fun calculateTotalMarks(){
        totalMarks = science1 + hindi1 + english1 + sst1 + math1
    }

    fun calculatePercentage(){
        percentage = (totalMarks.toDouble()/500)*100

    }
}



fun main(){

val student1 = Student(80,50,60,40,50)
student1.setName()
    println(student1.name)
    student1.calculateTotalMarks()
    student1.calculatePercentage()
    println(student1.totalMarks)
    println(student1.percentage)
    println(student1.math1)

    val student2 = Student(10,50,60,40,50, 60)
    student2.calculateTotalMarks()
    student2.calculatePercentage()
    println("Student 2 ${student2.totalMarks}")
    println(student2.percentage)
    println(student2.math1)
    val dog = Animal("Tommy", 12)
    println(dog.name)
    println(dog.age)
}