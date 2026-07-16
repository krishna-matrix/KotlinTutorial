package tutorial

// Requirement: Represent a fixed set of named constants — like states, directions, or modes.
// Key feature: Each constant is a singleton instance of the enum class. Can hold properties and functions.

enum class Quadrilateral(val area: Double){
    Rectangle(50.0){
        override fun unit() = "cm"
    },
    Square(80.0),
    Trapezium(40.0),
    Kite(55.0);

   open fun unit() = "metre"
}

enum class Status{
    START, PROGRESS, STOP
}

fun main(){
//    val quadType = Quadrilateral.Rectangle
//    println(quadType)
//    println(quadType.area)
//    println(quadType.unit())

    //enum class Built-in Properties and Methods
    val current = Status.START

    // 1. name: Returns the name of the constant as a String
    println(current.name)

    // 2. ordinal: Returns the zero-based position in the declaration
    println(current.ordinal)

    // 3. entries: Returns an immutable list of all constants (Modern Kotlin)
    // Replaces the older .values() array method
    println(Status.entries)

    // 4. valueOf(string): Finds a constant by its name string
    val fromString = Status.valueOf("START")
    println(fromString)
}