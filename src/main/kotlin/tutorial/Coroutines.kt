package tutorial

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

//fun main() = runBlocking {
//    launch {
//        delay(5000.milliseconds)
//        println("Coroutine Worked!")
//    }
//    println("Main Function")
//}

fun main(){
    println("Start")
    Thread.sleep(3000)
    println("End")
}


//fun main() = runBlocking {
//1. launch
//    Purpose: Start a coroutine and don't return a result.
//    Returns: Job
//  val job =  launch{
//
//        delay(1000.milliseconds)
//        println("Download Completed!")
//    }
//    println(job)
//
//    println("Program completed!")

//2. async
//    Returns a value.
//    Returns: Deferred<T>

//    val result = async{
//        delay(1000.milliseconds)
//        10+20
//    }
//
//    println(result.await())
//}

//suspend fun getUser(): String{
//    delay(1000.milliseconds)
//    return "ANW"
//}
//
//suspend fun main() {
//    val user = getUser()
//    println(user)
//}

//fun main() = runBlocking {
//    //	UI thread (Android, JavaFX, Swing)
//    launch (Dispatchers.Default){
//        println("Running on: ${Thread.currentThread().name}")
//    }
//    println("Dispatcher")
//}

//fun main() = runBlocking {
//    println("Running on: ${Thread.currentThread().name}")
//    withContext(Dispatchers.IO){
//        println("Running on: ${Thread.currentThread().name}")
//    }
//}

//suspend fun getUser(): String{
//    delay(2000.milliseconds)
//    return "User"
//}
//
//suspend fun getPosts(): String{
//    delay(2000.milliseconds)
//    return "Posts"
//}
//
//fun main() = runBlocking{
//    val startTime = System.currentTimeMillis()
//    val user = async { getUser() }
//    val posts = async { getPosts() }
//    println(user.await())
//    println(posts.await())
//    println("Time = ${System.currentTimeMillis() - startTime}")
//}

//fun main() = runBlocking<Unit> {
//    val job = launch {
//        repeat(10){index->
//            println("$index")
//            delay(1000.milliseconds)
//        }
//    }
//    delay(4000.milliseconds)
//    job.cancel()
//    println("cancelled")
//}


