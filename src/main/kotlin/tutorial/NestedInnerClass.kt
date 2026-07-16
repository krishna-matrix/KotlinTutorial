package tutorial

class Outer{
    val x = "Outer Class"

    class Nested{
        val y = "Nested Class"
        fun myFun() = "Nested Function"
    }

    inner class Inner{
        fun getX() = "Accessing from Inner class: $x"
    }
}

fun main(){
//    val nested = Outer.Nested()
//    println(nested.myFun())
//    println(nested.y)

    val inner = Outer().Inner()
    println(inner.getX())
}