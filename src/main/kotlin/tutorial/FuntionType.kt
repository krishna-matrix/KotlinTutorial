package tutorial

//1. Functional Interface or SAM (Single Abstract Method) Interface
//2. Extension function
//3. vararg
//4. infix function
//5. inline function
//6. anonymous function
//7. recursion function

//1. Functional Interface or SAM (Single Abstract Method) Interface

//fun interface Validator<T> {
//    fun validate(item: T): Boolean
//
//    fun log(){
//        println("Log")
//    }
//}
//
//val isPositive = Validator<Int> { it > 0 }
//val isNotBlank = Validator<String> { it.isNotEmpty() }
//val isEven = Validator<Int> { it % 2 == 0 }
//
//fun main() {
//    println(isPositive.validate(4))
//    println(isNotBlank.validate(""))
//    println(isEven.validate(5))
//   isEven.log()
//}

//2. Extension function
//fun Int.toDollar(): String{
//    return "$$this"
//}
//
//fun String.highlight():String = "**$this**"
//
//fun main(){
//    val dbl = 45
//    println(dbl)
//    println(dbl.toDollar())
//
//    println(34.toDollar())
//
//    println("ANW".highlight())
//}

//3. vararg

//fun <T> valueToList(vararg values:T):MutableList<T>{
//    val list:MutableList<T> = mutableListOf()
//    for(i in values){
//        list.add(i)
//    }
//    return list
//}
//
//fun sumNumbers(vararg numbers:Int):Int{
//    return numbers.sum()
//}
//
//fun modernLog(vararg msg:String,level:String){
//    println("level: $level, Count: ${msg.size}")
//}
//
//fun main(){
//    val mList = valueToList(1,3,7,6,4,3)
//
//    val sList = valueToList("Kotlin","JAVA", "Android","APP")
//
//    println(mList)
//    println(sList)

//    println(sumNumbers(2,3,5))
//
//    val itemsArray = intArrayOf(5,10,4)
//
//    //Spread Operator (*)
//    val total = sumNumbers(*itemsArray)
//    println(total)
//
//    val grandTotal = sumNumbers(4,3,*itemsArray,10)
//    println(grandTotal)

//    modernLog("Error 1","Error 2","Error 3","Error 4","Error 5", level = "Critical")
//}

//4. infix function

//class Accountant(val name:String){
//    infix fun approves(expense: String){
//        println("$name is approved the expense: $expense")
//    }
//}
//
//infix fun Int.addDaysTo(currentYear:Int):Int = currentYear +this
//
//fun main(){
//    val manager = Accountant("John")
//    manager.approves("SW Subscription")
//
//    //Infix
//    manager approves "ANW"
//
//    val year = 10 addDaysTo 2020
//    println(year)
//}

//5. inline function

//inline fun executeOps(action: () -> Unit) {
//    println("Executing before ops")
//    action()
//    println("Executing after ops")
//}
//
//fun main(){
//    executeOps {
//        println("Executing OPS")
//    }
//}

//Advanced Inline Control Modifiers
//When working inside an inline function, you gain access to three unique compiler control modifiers:
//
//1. noinline
//If your function accepts multiple lambdas, but you want to pass one of them to another regular function or save it as a variable, you must exclude it from inlining using noinline.
//
//inline fun manageCallbacks(inlineAction: () -> Unit, noinline savedAction: () -> Unit) {
//    inlineAction() // Inlined directly
//    val reference = savedAction // Valid because it's marked as noinline
//}
//
//2. crossinline
//By default, lambdas passed to inline functions allow non-local returns (using return to exit the outer calling function completely). If your inline function executes the lambda inside a nested context (like a local object or a background thread), you must mark it crossinline to forbid non-local returns and preserve execution safety.
//
//inline fun runOnThread(crossinline block: () -> Unit) {
//    val runnable = Runnable {
//        block() // Cannot allow 'return' here because it runs on another thread context
//    }
//}
//
//3. reified
//In standard Java/Kotlin generics, type information is erased at runtime (T becomes unreadable). By marking an inline function parameter as reified, the compiler replaces T with the literal concrete class type at the call site, allowing you to check types directly.
//
//// You can use T::class.java natively now!
//inline fun <reified T> Gson.fromJson(json: String): T {
//    return this.fromJson(json, T::class.java)
//}

//6. anonymous function

// 1. NORMAL FUNCTION
// Has a name. Declared at package or class level. Cannot be passed directly as a variable.
fun multiplyNormal(a: Int, b: Int): Int {
    return a * b
}

// 2. ANONYMOUS FUNCTION
// No name. Behaves like an expression. Explicitly states parameter types and return type.
val multiplyAnon = fun(a: Int, b: Int): Int {
    return a * b
}

// 3. LAMBDA EXPRESSION
// No name. Highly concise. Parameters are inside curly braces; return type is completely inferred.
//val multiplyLambda = { a: Int, b: Int -> a * b }
//
//fun runDemonstration() {
//    val collection = listOf(10,20,30,40,50)
//    //Executing Lambda loop
//    collection.forEach{item->
//        if(item==30){
//            return
//        }
//        println("Lambda Value : $item")
//
//    }
//    println("Inside function")

//Anonymous Function
//    collection.forEach(fun(item){
//        if(item==30){
//            return
//        }
//        println("Anon value is $item")
//    })
//
//    println("Inside Function 2")
//}
//
//fun main(){
//    println(multiplyNormal(3,2))
//    println(multiplyAnon(5,2))
//    println(multiplyLambda(7,2))
//    runDemonstration()
//}

//7. recursion function

fun factorial(n: Int): Int {
    //1. Exit Strategy
    if (n <= 1) return 1

    //2. Recursive Step (The Progression)
    return n * factorial(n - 1)
}

//Tail Recursion
tailrec fun tailRecursion(n: Int, acc: Int = 1): Int {
    if (n <= 1) return acc

    return tailRecursion(n - 1, n * acc)
}

fun main() {
    println(factorial(5))       //5*4*3*2*1
    println(tailRecursion(5))

}