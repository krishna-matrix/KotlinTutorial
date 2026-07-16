package tutorial

fun main() {
    val a = 5
    val b = 5
    if(a>b){
        println("a is greater")
    }else if(a<b){
        println("a is smaller")
    }else{
        println("a is equal to b")
    }
    println("Enter Your favourite colour")
    val colour = readln()
   if(colour =="red"){
       println("You belong to red group")
   } else if(colour == "blue"){
       println("You belong to blue group")
   } else{
       println("Not Applicable")
   }
 val house1 =   when(colour){
        "red" -> "Lion House"
        "blue" -> "Fish House"
        "green" -> "Plant House"
        "yellow" -> "Planet House"
        "white" -> "Peace House"
        else -> "Not Allocated"
    }

    val house = when {
        colour == "red" -> "Lion House"
        colour == "blue" -> "Fish House"
        colour == "green" -> "Plant House"
        colour == "yellow" -> "Planet House"
        colour == "white" -> "Peace House"
        else -> "Not Allocated"
    }



    println("Your House is $house")
}