package tutorial

open class Mobile (val production:Boolean, val budget:String){
    val brand = "Nokia"
    open val model = "C3"
    open val color = "silver"
    open val imeiNumber = "98398494987"
    var battery = "80"
    open val screenSize = "3"

  open  fun sendMsg(msg: String) {
        println("Message send: $msg")
    }

    fun makeCall() {
        println("Calling...")
    }

  open  fun checkBattery() {
        println("Check battery...")
    }

    fun receiveCall() {
        println("Receive call...")
    }
}

open class SmartPhone(production:Boolean, budget:String) : Mobile(production,budget) {
    val bluetooth = "5.3"
    val wifi = "5.34"
    override val model = "M10"
    override val color = "Mist White"
    override val imeiNumber = "98398490087"

    override var screenSize = "6"
init {
    battery = "89"
}
    override fun sendMsg(msg: String){
        println("Message send from smartphone: $msg")
    }

    fun interNet() {
        println("Internet...")
    }
 final   override   fun checkBattery() {
        println("Check battery in Smartphone...")
    }
}

class Smartphone1(production:Boolean, budget:String) : Mobile(production,budget){
    override fun sendMsg(msg: String){
        println("Message send from smartphone1: $msg")
    }
}
class Smartphone2(production:Boolean, budget:String) : Mobile(production,budget){
    override fun sendMsg(msg: String){
        println("Message send from smartphone2: $msg")
    }
}
class Smartphone3(production:Boolean, budget:String) : Mobile(production,budget){
    override fun sendMsg(msg: String){
        println("Message send from smartphone3: $msg")
    }
}

//Any place where you can use a superclass, you can use one of its subclasses instead.

class Emergency{
    fun broadcastMsg(mobile: Mobile){
        mobile.sendMsg("Emergency Evacuation")
    }
}

class SmartPhone4(production:Boolean, budget:String): SmartPhone(production,budget){
//    override   fun checkBattery() {
//        println("Check battery in Smartphone2...")
//    }
}
fun main() {
    val mobile = Mobile(true,"200K")
    mobile.makeCall()
    println(mobile.imeiNumber)

    val nextGen = SmartPhone(true,"300K")
    val obj1 = Smartphone1(true, "200K")
    val obj2 = Smartphone2(true, "200K")
    val obj3 = Smartphone3(true, "200K")
    val emg = Emergency()
    emg.broadcastMsg(mobile)
    emg.broadcastMsg(obj1)
    emg.broadcastMsg(obj2)
    emg.broadcastMsg(obj3)
    emg.broadcastMsg(nextGen)
    nextGen.makeCall()
    nextGen.sendMsg("Testing")
    println(nextGen.brand)
    println(nextGen.model)
    println(nextGen.color)
    nextGen.interNet()
    println(nextGen.battery)
    nextGen.checkBattery()

//    val sm2 = SmartPhone2(true,"230K")
//    sm2.checkBattery()
}