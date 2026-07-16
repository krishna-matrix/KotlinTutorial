package tutorial

abstract class Shape(val name:String){
    //abstract property
    abstract val description: String

    //Concrete property or non-abstract property
    val shapeType: String = "Geometry Shape"

    //abstract function
    abstract fun area(): Double
    abstract fun perimeter()

    //Concrete function or non-abstract function
    fun displayData(){
        val area = area()
        println("Shape Name: $name")
        println("Description: $description")
        println("Shape Type: $shapeType")
        println("Area : $area")
        perimeter()
    }
}

class Circle(radius: Int):Shape("Circle"){
    val r = radius
    override val description= "Circle with radius $r"


    override fun area(): Double {
        return 3.14*r*r
    }

    override fun perimeter() {
        println("perimeter: ${2*3.14*r}")
    }

}

class Rectangle(val width: Int, val height: Int):Shape("Rectangle"){
    override val description: String
        get() = "Rectangle with dimension $width x $height"

    override fun area(): Double {
        return width.toDouble()*height.toDouble()
    }

    override fun perimeter() {
       println("perimeter: ${2*(width+height)}")
    }

}

fun main(){
//val shape = Shape()       Cannot create object of an abstract class

//    val circle = Circle(5)
//    circle.displayData()
    val rect = Rectangle(2,5)
    rect.displayData()
}