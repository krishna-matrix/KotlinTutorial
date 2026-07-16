package pkg1

fun sendMsg(msg: String,send: Boolean, network: Boolean = true) {
    if(send && network){
        println("Msg send from pkg1: $msg")
    }else{
        println("Msg scheduled")
    }
}