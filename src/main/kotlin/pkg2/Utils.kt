package pkg2

fun sendMsg(msg: String,send: Boolean, network: Boolean = true) {
    if(send && network){
        println("Msg send from pkg2: $msg")
    }else{
        println("Msg scheduled")
    }
}