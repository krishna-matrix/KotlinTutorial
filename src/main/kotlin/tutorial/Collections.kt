package tutorial

fun main() {
    // val numbers = arrayOf(1,2,3,4,5,8)
//    println(numbers.size)
//    println(numbers.average())
//    println(numbers.sum())
//    for(num in numbers.reversed()){
//        println(num)
//    }

    // numbers[6]=9
    //println(numbers)

    // List Set Map

    //List
    val shopping = listOf("milk", "sugar", "ginger", "tea", "tea")
//    println(shopping)
//    val shopping2:List<String>
//
//    shopping2 = listOf("1,2")
//    println(shopping[0])        //INDEXED ACCESS OPERATORS
//    println(shopping.get(1))

//    for(item in shopping) {
//        println(item)
//    }

//    println(shopping.size)
//    println(shopping.count())

//    println("milks" in shopping)
//    println(shopping.contains("snacks"))

//    println(shopping.indexOf("teas"))
//shopping[0] = "water"

//    println(shopping.first())
//    println(shopping.last())
//    println(shopping.sorted())
//    println(shopping.reversed())
//    println(shopping.shuffled())

    //MutableList
//    val mShopping = mutableListOf("milk", "sugar", "ginger", "tea")
//    mShopping.add("milk")
//
//    mShopping.add(2, "salt")
//println(mShopping)
//    println(mShopping.count())
    //mShopping.remove("salt")
//    mShopping.removeAt(0)
//    println(mShopping)
//
//    mShopping.set(0,"Coffee")
//    println(mShopping.count())

//    val toAdd = listOf("cookies", "cream", "jam")
//    mShopping.addAll(toAdd)
    // println(mShopping)

//    val toRemove = listOf("milk", "ginger", "jam")
    // mShopping.removeAll(toRemove)

//    mShopping.retainAll(toRemove)
//    println(mShopping.clear())
//
//    val newList = mShopping.toList()

    //Set

    val friendSet = setOf("Alpha", "John", "Jim", "Jim")
    // println(friendList)
//    for(friends in friendSet) {
//        println(friends)
//    }
//    println("Jimmy" in friendSet)
//    println(friendSet.contains("John"))
//
//    println(friendSet.size)
//    println(friendSet.count())
//    if (friendSet.size > 4) {
//        println(friendSet.elementAt(3))
//    } else {
//        println("Index not available")
//    }
//    println(friendSet.indexOf("John"))
//    println(friendSet.first())
//    println(friendSet.last())
//    val listM = listOf("Alpha", "John", "Jim", "Jim", "Elsa", "Alpha")
//    println(listM.toSet())

//MutableSet
//    val mFriendSet = mutableSetOf("Alpha", "John", "Jim")
//    mFriendSet.add("Elsa")
//    mFriendSet.remove("John")
//    mFriendSet.clear()
//    println(mFriendSet)

    //removeAll, addAll, retailAll

    //Map
    //val personData = mapOf("name" to "john", "age" to 28, "location" to "New York", "Fname" to "john")
    // val mapData : Map<String, Int>

    val emailData = mapOf(
        "person1@anw.com" to "123Admin",
        "person2@anw.com" to "126Admin",
        "person3@anw.com" to "128Admin",
        "person4@anw.com" to "129Admin",
        "person5@anw.com" to "123Admin"
    )

//    println(emailData["person1@anw.com"])
//    println(emailData.getValue("person1@anw.com"))
//    println(emailData.contains("person1@anw.com"))
//    println(emailData.containsKey("person1@anw.com"))
//    println(emailData.containsValue("123Admin"))
//    println(emailData)
//    for((key,value) in emailData){
//        println("$key has password $value")
//    }

//    println("person1@anw.com" in emailData)
//    println("person1@anw.com" in emailData.keys)
//    println("123Admin" in emailData.values)
//    println(emailData.size)
//    println(emailData.count())

    //Mutable Map
    val mEmailData = mutableMapOf(
        "person1@anw.com" to "123Admin",
        "person2@anw.com" to "126Admin",
        "person3@anw.com" to "128Admin",
        "person4@anw.com" to "129Admin",
        "person5@anw.com" to "133Admin"
    )
//    mEmailData.put("person1@anw.com", "password")
//    mEmailData.remove("person5@anw.com","123Admin")
    val newEmail = mapOf(
            "person6@anw.com" to "143Admin",
        "person7@anw.com" to "1526Admin",
        "person8@anw.com" to "1258Admin"
    )
    mEmailData.putAll(newEmail)
//    mEmailData.clear()

//    println(mEmailData.values.toList())
    if(mEmailData.keys.size>mEmailData.values.toSet().size) {
        println("Duplicate values exist")
    }else{
        println("Unique values exist")
    }
    val newSet =mEmailData.entries
println(newSet)
}