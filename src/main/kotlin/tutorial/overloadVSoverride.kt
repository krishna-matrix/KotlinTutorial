package tutorial

class Calculator{
    //compile-time polymorphism OR static polymorphism
    fun add(a:Int, b:Int):Int{      //function Overload
        return a + b
    }

    fun add(a:Double, b:Double):Double{
        return a + b
    }

    fun add(a:Int, b:Double):Double{
        return a + b
    }
}

open class Animals {
    //runtime polymorphism OR dynamic polymorphism
  open  fun eat(){
        println("Animal is eating...")
    }
}

class Dog : Animals(){
  override  fun eat(){
        println("Omnivorous")
    }
}
class Cow : Animals(){
    override  fun eat(){
        println("herbivorous")
    }
}

fun main() {
    val cal = Calculator()
    val num = cal.add(2.2,3.3)
    val num2 = cal.add(2,3.3)
    println(cal.add(2,2))
    println(num)
    println(num2)
}