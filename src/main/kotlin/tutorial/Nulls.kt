package tutorial

fun fetchData(id: Int?) {
    println(id)
}

fun getResult(): Int? {
    return 26
}

class ABC {
    fun result(): Int {
        return 23
    }
}

class XYZ {
    var obj: ABC? = ABC()
}

fun main() {

//    var name: String? = "Kotlin"
//
//    var data: Int? = null
//    name = null
//    println(name)
//    name = "ANW"
//    data = 23
//    println(data)
//    fetchData(null)
//    println(getResult())

    //Array of Nulls
    val array1 = arrayOf("Kotlin","Java","Scala","Android", null, "mobile")
//    val array2 : Array<String?> = arrayOf("Kotlin","Java","Scala","Android")
//    array1[1] = null
//    array2[0] = null
//    println(array2[0])

    //Safe Call
    var obj: ABC? = ABC()
//   obj = null
println(obj!!.result())
    //Scope Function
//    obj?.let{
//        println(it.result())
//    }

//    for(item in array1) {
//        item?.let{
//            println(it)
//        }
////        println(item)
//    }

//    var xyz: XYZ? = XYZ()
    //xyz = null
    //xyz?.obj = null

    //Chain Safe call
//    val output = xyz?.obj?.result()
//    println(output)
//   println(obj?.result())

//   if(obj!=null){
//      println( obj.result())
//   }

//    val data1 = if(getResult()!=null) getResult() else -1
   //Elvis Operator
    val data1 = getResult() ?: -1
  //  println(data1)

}