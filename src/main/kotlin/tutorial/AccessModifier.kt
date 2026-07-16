package tutorial

open class Base {
    //public, private, internal, protected
    val a = 4
    private val b = 5
    internal val c = 6
    protected val d = 7
    val e = 8

    fun show(){
        println(a)
        println(b)
        println(c)
        println(d)
        println(e)
    }

  fun show2(){
        println("Show2")
    }
  private  fun show3(){
        println("Show3")
    }
  protected  fun show4(){
        println("Show4")
    }
  internal  fun show5(){
        println("Show5")
    }
    fun show6(){
        show3()
    }
}

class Derived : Base() {
    fun display() {
//        println(a)
//        println(c)
//        println(d)
//        println(b)        Private - Error
        show4()
    }
}


fun main() {
    val obj = Derived()
    val parent = Base()
//    parent.show4()
//    println(parent.b)
//    obj.show()
//    parent.show3()
//println(parent.d)
    obj.display()
}