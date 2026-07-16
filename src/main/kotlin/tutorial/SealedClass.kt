package tutorial

//enum class MessageType(var msg:String){
//    SUCCESS("Success"),
//    FAILURE("Failure")
//}

sealed class MessageType
class MessageSuccess(val message: String) : MessageType()
class MessageFailure(val message:String, val e: Exception) : MessageType()

fun fetchData(id:Int):MessageType{
    return when(id){
        1 -> MessageSuccess("Successfully fetched data")
        2 -> MessageFailure("Failed to fetch data", Exception("Not Available"))
        3-> MessageSuccess("Yah!!")
        else -> MessageFailure("Unknown error", Exception("Unknown error"))
    }
}

fun main(){
    val result = fetchData(4)

    val myMsg = when(result){
        is MessageSuccess -> result.message
        is MessageFailure -> result.message + " Exception: " + result.e.message
    }

    println(myMsg)
}