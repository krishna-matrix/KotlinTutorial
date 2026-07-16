package tutorial

//let, apply, run, also, with

fun sendNotification(address: String?): String {
    println(address)
    return "Notification sent!"
}

fun getNextAddress(): String? {
    return "anw@android.com"
}

class Client {
    var token: String? = null
    fun connect() = println("connected!")
    fun authenticate() = println("authenticated!")
    fun getData(): String = "Mock data"
}


class Userz(val name:String, val age:Int)

class Canvas {
    fun rect(x: Int, y: Int, w: Int, h: Int): Unit = println("$x, $y, $w, $h")
    fun circ(x: Int, y: Int, rad: Int): Unit = println("$x, $y, $rad")
    fun text(x: Int, y: Int, str: String): Unit = println("$x, $y, $str")
}

fun main() {
    // 1. let()
    // Runs a block of code with the object as "it". Returns the LAMBDA RESULT (not the object itself).
    // Best use: null safety checks with ?.let { }

//    var nullableName: String? = null
//    nullableName?.let{
//        println(it)
//    }

    // Chaining transformations cleanly
//    val chained = " hello anw ".let{it.trim()}.let{it.split(" ")}
//    println(chained)

//    val address:String? = getNextAddress()
//    val confirm = if(address!=null){
//        sendNotification(address)
//    }else{
//        null
//    }
//    println(confirm)
//
//    println("From Let")
//    val confirm2 = address?.let{
//        sendNotification(address)
//    }
//    println(confirm2)

    // 2. apply()
    // Runs a block with the object as "this". Returns THE OBJECT ITSELF (not the lambda result).
    // Best use: object initialization / builder pattern.

    //StringBuilder is a mutable sequence of characters used to efficiently create and manipulate strings.
//    val sb = StringBuilder().apply{
//        append("Hello")
//        append(",")
//        append("Kotlin")
//    }
//    println(sb.toString())
//
//    val configuredList = mutableListOf<String>().apply{
//        add("Kotlin")
//        add("Java")
//        add("Compose")
//        add("Android")
//        sortDescending()
//    }
//    println(configuredList)

//    val client = Client()
//    client.token = "as32d22"
//    client.connect()
//    client.authenticate()
//    println(client.getData())
//
//    println("From Apply")
//    val client2 = Client().apply {
//        token = "as32d22"
//        connect()
//        authenticate()
//        getData()
//    }
//    println(client2)

    // 3. run()
    // Runs a block with the object as "this" (like apply). Returns the LAMBDA RESULT (like let).
    // Also works without a receiver as a simple block.

//    val info = "hello".run{
//       val up= uppercase()
//        "$up has $length characters"
//    }
//    println(info)

    // run without receiver — groups related logic into a block
//    val computed = run{
//        val x =5
//        val y =4
//        x*y
//    }
//    println(computed)
//
//    val client = Client().apply{
//        token ="223ede33"
//    }
//
//    val result = client.run{
//        connect()
//        authenticate()
//        getData()
//    }
//    println(result)

    // 4. also()
    // Runs a side-effect block with the object as "it". Returns THE OBJECT ITSELF.
    // Best use: logging, debugging, or mutating mid-chain.

//    val processingList = mutableListOf(1,2,3).also{
//        println("Before : $it")
//    }.also{it.add(9)}
//        .also{println("After add : $it")}
//        .also{it.remove(1)}
//    .also{println("After remove : $it")}

//    val medal = listOf("Gold","Silver","Bronze")
//
//    val modifiedMedal = medal.map{it.uppercase()}.filter{it.length>4}
//    println(modifiedMedal)
//
//    println("Log")
//    val modifiedMedal2 =medal.map{it.uppercase()}.also{println(it)}
//        .filter{it.length>4}
//        .also{println(it)}
   // println(modifiedMedal2)

    // 5. with()
    // NOT an extension function — takes the object as an argument. Uses "this" inside the block. Returns the lambda result.
    // Best use: calling multiple methods on the same object.

//    val alice = Userz("Alice", 29)
//    val profile = with(alice){
//        println(name)
//        println(age)
//        "Profile: $name, $age"
//    }
//    println(profile)

    val canvas = Canvas()
    canvas.text(10, 10, "Foo")
    canvas.rect(20, 30, 100, 50)
    canvas.circ(40, 60, 25)

    canvas.text(15, 45, "Hello")
    canvas.rect(70, 80, 150, 100)
    canvas.circ(90, 110, 40)

    canvas.text(35, 55, "World")
    canvas.rect(120, 140, 200, 75)
    canvas.circ(160, 180, 55)

    canvas.text(50, 70, "Kotlin")

    with(canvas) {
        text(10, 10, "Foo")
        rect(20, 30, 100, 50)
        circ(40, 60, 25)
        text(15, 45, "Hello")
        rect(70, 80, 150, 100)
        circ(90, 110, 40)
        text(35, 55, "World")
        rect(120, 140, 200, 75)
        circ(160, 180, 55)
        text(50, 70, "Kotlin")
    }
}