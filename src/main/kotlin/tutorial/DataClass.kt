package tutorial

class Recipe(val name: String, val type: String = "Veg"){

}

data class PizzaRecipe(val name: String, val type: String, val size:Int=5, val shape:String = "Circle"){
    var mainIng : String = ""
}

fun main(){

//    println("From Normal CLASS")
//    val recipe = Recipe("Pizza","Veg")
//    val recipe1 = Recipe("Pizza","Veg")
//    val recipe2 = recipe1
//    println("${recipe.name}, ${recipe.type}")
//    println("${recipe1.name}, ${recipe1.type}")
//    println(recipe == recipe1)
//    println(recipe.equals(recipe1))
//    println(recipe.toString())
//    println(recipe1.toString())
//    println(recipe.hashCode())
//    println(recipe1.hashCode())
//    println(recipe2.hashCode())
//    println(recipe === recipe1)
//    println(recipe2 === recipe1)
//println("From DATA CLASS")
    val pizza = PizzaRecipe("Pizza","Veg" )
    pizza.mainIng="Vegetables"
    val pizza1 = PizzaRecipe("Pizza","Veg")
    pizza1.mainIng="Dry fruits"
    val pizza4 = PizzaRecipe(size = 6, name = "Piz",type =  "crt", shape= "rect")
    val pizza2 = pizza1
//    println(pizza.mainIng)
//    val pizza3 = pizza.copy(size = 8)
//    println(pizza1.toString())
//    println(pizza3.toString())

//    println("${pizza.name}, ${pizza.type}")
//    println("${pizza1.name}, ${pizza1.type}")

    //Destructuring Data Object
//    println(pizza.component1())
//    println(pizza.component4())
//
//    val (name,type, size) = pizza
//    println("$name,$type,$size")


    println(pizza == pizza1)
    println(pizza.equals(pizza1))
//    println(pizza.toString())
//    println(pizza1.toString())
//    println(pizza.hashCode())
//    println(pizza1.hashCode())
//    println(pizza2.hashCode())
//    println(pizza === pizza1)
//    println(pizza2 === pizza1)
}