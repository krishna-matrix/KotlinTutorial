package tutorial

//class Box<T>(var item: T)       //Class - T, List - E, Key - K, Value- V
//
//fun <T> printItem(item:T){
//    println(item)
//}
//
//fun <T>returnItem(item:T):T{
//    return item
//}
//
//class Cart<A,B>(val name:A, val price:B)

//class Calculators<T: Number>(val num:T){
//    fun square(){
//        println(num.toDouble()*num.toDouble())
//    }
//}

abstract  class RaceAnimal(var name:String)

class Dogs(name:String):RaceAnimal(name)
class Cat(name:String):RaceAnimal(name)
class Horse(name:String):RaceAnimal(name)


class RaceCompetition<T: RaceAnimal>(var vet:Vet<T>){       //InVariant
    val scores:MutableMap<T,Int> = mutableMapOf()


    fun addPoint(t:T, score:Int){
        if(score>0){
            scores[t] = score
        }
    }

    fun getWinner():MutableSet<T>{
        val highestScore = scores.values.max()
        val winner: MutableSet<T> = mutableSetOf()
        for((t,score) in scores){
            if(score == highestScore){
                winner.add(t)
            }
        }
        return winner
    }

}

interface Dealer<out T>{        //covariant - You can only return T, cannot accept it as parameter in function
    fun sell():T
}

class DogDealer():Dealer<Dogs>{
    override fun sell(): Dogs {
       println("Dog Dealer")
           return Dogs("")
    }
}
class CatDealer():Dealer<Cat>{
    override fun sell(): Cat {
        println("Cat Dealer")
        return Cat("")
    }
}
class HorseDealer():Dealer<Horse>{
    override fun sell(): Horse {
        println("Horse Dealer")
        return Horse("")
    }
}

class Vet<in T: RaceAnimal>{        //Contravariant - you can only accept T, cannot return
    fun treatment(t:T){
        println("Treating ${t.name}")
    }
}

fun main() {

//    val cat  = RaceCompetition<Cat>()
//    val jimmy = Cat("Jimmy")
//    cat.addPoint(Cat("Jenny"), 70)
//    cat.addPoint(jimmy, 60)
//    cat.addPoint(Cat("Elsa"),60)
//    cat.addPoint(Cat("Ronny"),50)
//    cat.addPoint(Cat("Luck"),78)
//    cat.addPoint(Cat("Romo"),65)
//
//    val winnerCat = cat.getWinner().first()
//    println(winnerCat.name)

//    val animal  = RaceCompetition<RaceAnimal>()
//    val jimmy = Cat("Jimmy")
//    animal.addPoint(Cat("Jenny"), 70)
//    animal.addPoint(jimmy, 60)
//    animal.addPoint(Dogs("Elsa"),60)
//    animal.addPoint(Dogs("Ronny"),50)
//    animal.addPoint(Horse("Luck"),78)
//    animal.addPoint(Horse("Romo"),65)
//
//    val winnerAnimal = animal.getWinner().first()
//    println(winnerAnimal.name)

//    val dogDealer = DogDealer()
//    val horseDealer = HorseDealer()
//    val catDealer = CatDealer()

//    catDealer.sell()
//    dogDealer.sell()
//    horseDealer.sell()

//    val catDealer2 : Dealer<Cat> = CatDealer()
//    val animalDealer : Dealer<RaceAnimal> = CatDealer()     //covariant - you can use a subtype in place of a supertype.
//    animalDealer.sell()

    val catVet = Vet<Cat>()
    val dogVet = Vet<Dogs>()
    val horseVet = Vet<Horse>()
    val animalVet = Vet<RaceAnimal>()

    catVet.treatment(Cat("simba"))
    dogVet.treatment(Dogs("Lucy"))
    horseVet.treatment(Horse("Luck"))

    val newRace = RaceCompetition<Cat>(catVet)
    val newRace2 = RaceCompetition<Cat>(animalVet)      //Contravariant - you can use a supertype in place of a subtype.

//    val box = Box("Kotlin")
//
//    val box2 = Box<Int>(1234)
//
//    val box3 = Box(1234)
//    val box4 = Box(1234.45)     //Type Inference
//
//
//    val name: String = box.item
//    val name2:Int = box2.item
//    val name3 = box.item
//
//    println(box.item)
//    println(box2.item)

//    println(name)
//    println(name2)
//    println(name3)

//    printItem("Kotlin")
//    printItem(34)
//    printItem(34.45)

//    println(returnItem("kotlin"))
//    println(returnItem(34))
//    println(returnItem(true))

//    val cart = Cart("book", 233.50)
//    printItem("${cart.name} has price ${cart.price}")

//    val calculators = Calculators(0)
//    calculators.square()
}