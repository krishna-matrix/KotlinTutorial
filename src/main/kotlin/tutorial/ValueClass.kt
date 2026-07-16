package tutorial

@JvmInline
value class UserId(val value:Int)

@JvmInline
value class Password(val value: String)

fun login(userId: UserId, password: Password) {
    println("Login Done")
}

fun main(){
    val id = UserId(2354)
    val password = Password("Alpha@1234")

    login(id,password)
}