package tutorial

fun main() {

  val fruits = arrayOf("apple", "orange", "grapes", "mango", "berry")
    val nums = arrayOf(30, 45, 65, 32, 45, 45)

    println(fruits[1])
    println(nums[0])
    nums.set(0, 43)
//    nums = arrayOf(23,34,54,65,76,87)
    println(nums[0])

    //explicitly define the array’s type

    val animal1: Array<String> = arrayOf("monkey", "cow","dog", "cat")
    val animal: Array<String>
    println()
     animal = arrayOf("monkey", "cow","dog", "cat")
    println(animal[0])
    println(animal.size)

    val nullArray = arrayOfNulls<Int>(5)
    nullArray[0] = 2
    nullArray[1] = 3
    println(nullArray[0])
    println(nullArray[1])
    println(nullArray[2])

    val array3 = Array(5){i -> i*2}
    println(array3[3])

    //Using specialized primitive arrays

    val array4 = intArrayOf(2,3,4,5,6)
    println(array4[2])
//    array4[1] = 6
    array4.set(1,5)
    println(array4[1])

  //byteArrayOf(), shortArrayOf(), longArrayOf(), floatArrayOf(), doubleArrayOf(), charArrayOf(), booleanArrayOf()

    //Iteration and Traversal

    val fruits2 = arrayOf("apple", "orange", "grapes", "mango", "berry")
    for(i in fruits2){
        print("$i, ")
    }

    fruits2.forEach {
        println(it)
    }

        fruits2.forEach {item ->
        println(item)
    }

    for((index, item) in fruits2.withIndex()){
        println("index $index has $item")
    }

    for (i in fruits2.indices){
        println("$i has ${fruits2[i]}")
    }

    fruits2.forEachIndexed { index, item ->
        println("$index has $item")
    }

    //Common Array Operations
    val fruits3 = arrayOf("apple", "orange", "grapes", "mango", "berry","pineapple","tomato")
   val numArray = arrayOf(3,4,34,65,37,60,50,80,59)
    println(fruits3.contains("potato"))
    println(fruits3.indexOf("mango"))
    println(numArray.find { it>40 })
    numArray.sortedArray().forEach { println(it) }
    numArray.filter { it<50 }.forEach { println(it)}
    numArray.map { it-2 }.forEach { println(it)}

    val combinedArray = numArray + arrayOf(344,356,766)
    combinedArray.forEach { println(it) }
    println(combinedArray.isEmpty())

   //Array Conversion in collection

    //Array Comparison
    val arr1 = arrayOf(1,2,3)
    val arr2 = arrayOf(1,2,3)
    val arr3 = arrayOf(3,1,2)
    println(arr1.contentEquals(arr2))
    println(arr1.contentEquals(arr3))




}