package tutorial

abstract class Bird {
    val className = "Ancient"
    abstract fun eat()
    abstract fun sleep()

}

interface Fly {
    val wings: String
    val bodyWeight: String
        get() = "50 gm"

    fun fly()
    fun speed() {
        println("It can fly up to 40 mile per hour")
    }
}

interface Shipping{
    fun maxWeightShipping()
}

class Sparrow : Bird(), Fly {
    override val wings: String
        get() = "Natural Wings"
    override val bodyWeight = "80 gm"
    override fun eat() {
        println("It can eat insect and seeds")
    }

    override fun sleep() {
        println("It can sleep up to 6 hr")
    }

    override fun fly() {
        println("It can fly up to 12 hr")
    }

}

class Aeroplane : Fly, Shipping {
    override val wings: String
        get() = "Artificial Wings"
    override val bodyWeight = "1225kg"
    override fun fly() {
        println("It can fly up to 16 hr")
    }

    override fun speed() {
        println("Max speed up to 200 miles per hour")
    }

    override fun maxWeightShipping() {
        println("Max weight for shipping 200 kg")
    }

}

class Drone:Fly{
    override val wings: String
        get() = "4 wings"

    override val bodyWeight = "200 gm"
    override fun fly() {
       println("It can fly up to 4 hr")
    }
    override fun speed() {
        println("Max speed up to 10 miles per hour")
    }

}

class SuperDrone(drone: Fly) : Fly by drone {
    override val wings: String
        get() = "6 wings"
}

interface A{
    fun myFun(){
        println("A")
    }
}
interface B{
    fun myFun(){
        println("B")
    }
}

class X : A, B{
    override fun myFun() {
       super<A>.myFun()
        super<B>.myFun()
    }

}

fun main() {
    val x = X()
    x.myFun()

//    val sparrow = Sparrow()
//    println(sparrow.wings)
//    val plane = Aeroplane()
//    println(plane.wings)
//    plane.maxWeightShipping()

//    val drone = Drone()
//    println(drone.wings)
//
//    val superDrone = SuperDrone(drone)
//    println(superDrone.wings)
//    superDrone.speed()
//    println(superDrone.bodyWeight)
}