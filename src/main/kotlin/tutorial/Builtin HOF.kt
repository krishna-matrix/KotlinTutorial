package tutorial

import java.math.BigDecimal

data class Grocery(
    val name: String,
    val category: String,
    val weight: String,
    val unitPrice: Double,
    val unit: Int
)

data class Team(val name: String, val member: List<String>)
data class Order(val item:String, val qty:Int, val price: Double)
data class Person(val name: String, val age: Int)
data class Students(val name: String, val grade: String)
data class User(val name: String, val age: Int)
fun main() {
    val grocery = listOf(
        Grocery("Tomatoes", "Vegetable", "1KG", 40.0, 2),
        Grocery("Green Pea", "Vegetable", "1KG", 50.0, 3),
        Grocery("Potato", "Vegetable", "1KG", 10.0, 5),
        Grocery("Apple", "Fruit", "2KG", 120.0, 2),
        Grocery("milk", "dairy", "1l", 40.0, 2),
        Grocery("Paneer", "dairy", "1KG", 200.0, 2)
    )

    val ints = listOf(1, 2, 3, 4, 5, 6)

//Transform

// 1. map()
// Transforms every element using a lambda. Returns a NEW list of the SAME size.
//    println(ints.map { it - 1 })
//    println(grocery.map { it.unit * 2 })
//    println(grocery.map{it.unitPrice-2.0})

// 2. mapIndexed()
// Like map() but the lambda also receives the element's index.
//    val strings = listOf("a","b","c","d","e")
//    println(strings.mapIndexed { i, v -> "index $i has $v value" })
//
//    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat","Sun")
//    println(days.mapIndexed{index, day->"${index+1} : $day"})

// 3. mapNotNull()
// Transforms each element AND skips null results in one step. Great for safe parsing
//    val parsed = listOf("1","two","3","four","5","six")
//    println(parsed.map { it.toIntOrNull() })
//    println(parsed.mapNotNull { it.toIntOrNull() })
//
//    val words = listOf("Kotlin","", "Java","", "Scala", "Groovy")
//    println(words.mapNotNull{it.ifBlank{null}})

// 4. mapKeys()
// Transforms the KEYS of a Map, leaving values untouched.

//    val scoreMap = mapOf("Alex" to 80, "John" to 90, "James" to 50)
//    println(scoreMap.mapKeys{(K,_)->K.uppercase()})
//    println(scoreMap.mapKeys{(K,_)->"user_$K"})

    // 5. mapValues()
    // Transforms the VALUES of a Map, leaving keys untouched.
//    println(scoreMap.mapValues {(_,v)-> v+5  })

//    val grade = scoreMap.mapValues{(_,v)->
//        when{
//            v>=90 -> "A"
//            v>=75 -> "B"
//            else-> "C"
//        }
//    }
//    println(grade)

    // 6. flatten()
    // Collapses a List<List<T>> into a single flat List<T>. Use this when you already have nested lists (no transform needed).

//    val nestedNumber = listOf(listOf(1,2,3),listOf(5,6),listOf(7,8,9))
//    println(nestedNumber.flatten())

    // 7. flatMap()
    // Transforms each element into a LIST, then flattens all those lists into one single flat list. Think: "map then flatten"

//    val sentence = listOf("Kotlin is Good", "for Native Android", "Development")
//    println(sentence.flatMap { it.split(" ") })

//    val teams = listOf(
//        Team("Alpha", listOf("Alice", "Alex")),
//        Team("Beta", listOf("John", "Jimmy","Sam")),
//        Team("Charlie", listOf("Zendya", "Rocky"))
//    )
//    val memberName = teams.flatMap { it.member }
//    println(memberName)

    //Filter

// 8. filter()
// Keeps only elements where the predicate returns TRUE. Returns a sublist — original is never modified.
//val vegetables = grocery.filter{it.category=="dairy"}
//    println(vegetables)
//println(ints.filter{it%2==0})

// 9. filterNot()
// Opposite of filter() — keeps elements where predicate is FALSE.

//    val nonVegetable = grocery.filterNot { it.category=="Vegetable" }
//    println(nonVegetable)
//
//println(ints.filterNot{it%2==0})

// 10. filterIndexed()
// Filter using BOTH the index and the value together.
//    val letters = listOf("a","b","c","d","e")
//    val evenIndexValue = letters.filterIndexed { i, _ -> i%2!=0 }
//    println(evenIndexValue)
//
//    val specifValue = listOf(10,20,30,40,50,60,70,80)
//    println(specifValue.filterIndexed{i,v -> i%2==0 && v>40})

    // 11. filterIsInstance()
// Filters AND smart-casts elements to a specific type. Result list is already typed — no casting needed.

//    val mixed:List<Any> = listOf(1,"one",2.3,"world",3,4,4.3,"Kotlin")
//    val stringValue = mixed.filterIsInstance<String>()
//    println(stringValue)
//
//    val intValue = mixed.filterIsInstance<Int>()
//    println(intValue)
//
//    val decimalValue = mixed.filterIsInstance<Double>()
//    println(decimalValue)

    // 12. filterNotNull()
// Removes all null values from a nullable list. The result type upgrades from List<T?> to List<T>.

//    val nullable = listOf(1,null,4,6,null, 9, 10, null)
//    println(nullable.filterNotNull())
//
//        val nameOfTeam = listOf("Alex",null,"John",null, "Adam", null)
//    println(nameOfTeam.filterNotNull())

    // 13. partition()
// Splits a list into TWO lists in a single pass: First list:  elements where predicate is TRUE Second list: elements where predicate is FALSE
//val (even, odd) = (1..20).partition { it%2==0 }
//    println(even)
//    println(odd)
//
//    val studentGrade = listOf(30,45,50,60,30,50,70,80)
//    val (passed, failed) = studentGrade.partition{it>35}
//    println(passed)
//    println(failed)

    // 14. takeWhile()
// Takes elements from the START as long as the condition holds. STOPS at the very first element that fails — even if later elements would pass.

//    val newNum = listOf(1,4,3,2,3,8,4,3,2)
//    println(newNum.takeWhile{it<5})
//
//    val newString = listOf("Cat","Dog","Hat","Monkey","hen")
//    println(newString.takeWhile { it.length==3 })

    // 15. dropWhile()
// Drops elements from the START while the condition holds. Returns everything from the FIRST failure onward.
//    println(newNum.dropWhile { it<5 })

    //Reduce

// 16. fold()
// Accumulates a SINGLE VALUE starting from an initial seed. Safe on empty lists (just returns the seed).

//    val foldNum = listOf(1, 2, 3, 4, 5)
//    println(foldNum.fold(1){ sum, element -> sum + element })
//    println(foldNum.fold(3){ prod, element -> prod* element })

    // 17. foldRight()
// Like fold() but processes elements from RIGHT to LEFT. Note: lambda parameters are reversed — (element, accumulator)
//    println(foldNum.foldRight(1){sum, element -> sum + element}

    // 18. reduce()
// Like fold() but uses the FIRST element as the initial value. Throws NoSuchElementException on an EMPTY list. Use fold() when the list might be empty.
//    val reduceNum = listOf(3,7,2,3,4,5,6,1,12,4)
//    println(reduceNum.reduce{acc, n -> acc+n})
//
//    println(reduceNum.reduce{acc, n -> if(n>acc) n else acc})
//
//    // Safe alternative for possibly-empty lists:
//    val safeMax = emptyList<Int>().reduceOrNull {acc, n -> if(n>acc) n else acc}
//    println(safeMax)

    // 19. runningFold()
// Like fold() but returns ALL intermediate accumulator values. First element is always the initial seed. Great for prefix sums, running totals, etc.
//    val prefixNum = listOf(1, 2, 3, 4, 5)
//    println(prefixNum.runningFold(0){ a, b -> a+b})
//    println(prefixNum.runningFold(1){ a, b -> a*b})

    // 20. runningReduce()
// Like reduce() but returns ALL intermediate results. First element is the first list element (no external seed).
//    val reduceNum = listOf(3,7,2,3,4,5,6,1,12,4)
//    println(reduceNum.runningReduce{acc, n -> acc+n})
//
//    println(reduceNum.runningReduce{acc, n -> if(n>acc) n else acc})

    // 21. sumOf()
// Sums elements using a numeric selector lambda. Works with Int, Long, Double, BigDecimal, etc.
//val orders = listOf(Order("Book",2,200.0),
//    Order("Pen",10,100.0),
//    Order("Register",5,250.0),
//    Order("Pencil",5,50.0))

//    println(orders.sumOf{it.qty})
//    println(orders.sumOf{it.price})
//    println(orders.sumOf{it.qty*it.price})

//deprecated
//    println(orders.sumBy{it.qty})
//    println(orders.sumByDouble{it.price})

//    val totalNameLength = listOf("Kotlin","Java","Scala")
//    println(totalNameLength.sumOf{it.length})

    // 22. any()
// Returns TRUE if AT LEAST ONE element matches the predicate. Short-circuits — stops as soon as a match is found.

//    val examScore = listOf(78,30,28,90,34,67,92,56)
//    println(examScore.any{it>95})

    // 23. all()
// Returns TRUE only if EVERY element matches the predicate. Short-circuits — stops at the first failure. Returns TRUE vacuously for empty lists.

//    val evenList = listOf(2,4,6,8,9,4,2)
//    println(evenList.all{it%2==0})

    // 24. none()
// Returns TRUE if NO element matches the predicate. Opposite of any(). Also vacuously true for empty lists.
//    println(listOf(1,2,3).none{it>5})

    // 25. count()
// Counts how many elements satisfy the predicate.
//    println(listOf(1,2,3,4,5,6).count{it%2==0})
//    println(listOf("Kotlin","World","Android","Apple").count{it.startsWith("Q")})

    // 26. takeIf()
// Returns the object if the predicate is TRUE, otherwise null. Great for conditional processing in a chain.

//    println("Kotlin".takeIf{it.length>7})
//    println(42.takeIf{it%2==0})

    // 27. takeUnless()
// Returns the object if the predicate is FALSE, otherwise null. The exact inverse of takeIf().
//    println("Kotlin".takeUnless{it.length>7})
//    println(42.takeUnless{it%2==0})

    //Ordering
// 28. sortedBy()
// Sort by a key selector. Original list is NOT modified. Returns a new sorted list in ASCENDING order.

//    val people = listOf(
//        Person("Charlie", 30),
//        Person("Alice", 25),
//        Person("Bob", 45),
//        Person("Diana", 22)
//    )

//    val byAge = people.sortedBy{it.age}
//    println(byAge)
//    println(byAge.map{"${it.name} : ${it.age}"})
//
//    val byName = people.sortedBy{it.name}
//    println(byName.map{"${it.name} : ${it.age}"})

    //29. sortedByDescending()
    // Same as sortedBy() but in DESCENDING order.
//    val descendingOrder = people.sortedByDescending { it.age }
//    println(descendingOrder.map{"${it.name} : ${it.age}"})
//
//    val animals = listOf("cat","mouse","dog","zebra","elephant").sortedByDescending { it.length }
//    println(animals)

    // 30. sortedWith()
    // Sort using a full Comparator — enables multi-key sorting. Use compareBy { } or compareByDescending { } helpers.

//    val peopleSameAge = listOf(
//        Person("Charlie", 25),
//        Person("Alice", 30),
//        Person("Bob", 25),
//        Person("Diana", 30)
//    )

    // Sort by age first, then alphabetically by name for ties

//    val multiSort = peopleSameAge.sortedWith(
//        compareBy({it.age},{it.name})
//    )
//
//    println(multiSort.map{"${it.name} : ${it.age}"})

    // 31. minBy()
// Finds the element with the SMALLEST key.

//    println(people.minBy{it.age})

    // 32. maxBy()
// Finds the element with the Largest key.
//    println(people.maxBy{it.age})

    // 33. minByOrNull()
    // Finds the element with the SMALLEST key. Returns null if the list is empty (safe — no exception).
//    println(people.minByOrNull{it.age})
//
//    println(emptyList<Int>().minByOrNull{it})

    // 34. maxByOrNull()
// Finds the element with the LARGEST key. Returns null if the list is empty.
//    println(people.maxByOrNull{it.age})
//    println(emptyList<Int>().maxByOrNull{it})

    // 35. groupBy()
// Groups elements into a Map<Key, List<Value>> using a key selector. Every key maps to ALL elements that share that key.
//    val students = listOf(
//        Students("Alice", "A"),
//        Students("Bob", "B"),
//        Students("Charlie", "A"),
//        Students("Diana", "C"),
//        Students("Eve", "B")
//    )
//
//    val byGrade = students.groupBy { it.grade }
//    println(byGrade)
//    println(byGrade.keys)
//    println(byGrade.values)
//
//    println(byGrade.mapValues{ (_,v) -> v.map{it.name}})

    // groupBy with an optional value transform
//    val namesByGrade = students.groupBy(
//        keySelector = { it.grade },
//        valueTransform = { it.name.uppercase() }
//    )
//    println(namesByGrade)

    // Group numbers into "small" vs "large"
//    val numGroups = (1..10).groupBy{if(it<=5) "small" else " large"}
//    println(numGroups)

    // 36. associateBy()
    // Builds a Map where each element is a VALUE, keyed by the selector. If two elements share the same key, the LAST one wins.
//    val users = listOf(User("Alex", 23),
//        User("John", 45),
//        User("Rhea", 27),
//        User("Harry", 24),
//        User("Bob", 34),
//        User("Alex", 30))
//
//    val byName = users.associateBy { it.name }
//    println(byName["Alex"])
//    println(byName)

    // With key + value transform
//    val nameToAge = users.associateBy(
//        keySelector = { it.name },
//        valueTransform = { it.age }
//    )
//    println(nameToAge)

    // 37. associateWith()
// Builds a Map where each element IS the key and the lambda provides the value for each key.

//    val wordLengths = listOf("apple","banana","grapes","kiwi").associateWith { it.length }
//    println(wordLengths)
//    println(wordLengths.keys)
//    println(wordLengths.values)
//
//    val numList = listOf(1, 2, 3, 4, 5, 6).associateWith { it*it }
//    println(numList)

    //38. distinct()
// Removes duplicate elements, keeping FIRST occurrence of each.
//    println(listOf(1,1,1,2,3,4,9,5,4,4,3,7).distinct())
//    println(listOf("a","c","a","k","c").distinct())

    // 39. distinctBy()
// Removes elements that share the same KEY. Keeps first per key.
//    data class Tag(val name: String, val id: Int)
//
//    val tags = listOf(Tag("kotlin", 1), Tag("kotlin", 2), Tag("java", 3))
//    println(tags.distinctBy { it.name })

    // 40. chunked()
// Splits a list into sublists of a fixed size. The LAST chunk may be smaller if the list doesn't divide evenly.
//    println((1..9).chunked(4))

    // chunked with a transform applied to each chunk
//    val chunkedSum = (1..9).chunked(3){it.sum()}
//    println(chunkedSum)

    // 41. windowed()
// Creates a SLIDING WINDOW of given size across the list. Each window overlaps the previous one by (size - step) elements.
//    println((1..9).windowed(4))

    //custom step size
//    println((1..9).windowed(4,step = 3))

    // Allow partial windows at the end
//    println((1..9).windowed(4, partialWindows = true))

    // Moving average — classic use case
//    val stockPrices = listOf(100.0,102.0,98.0,105.0,110.0,108.0)
//    val movingAvg = stockPrices.windowed(3){
//        it.average().let{"%.2f".format(it)}
//    }
//    println(movingAvg)

    //Zip & Join
// 42. zip()
// Pairs up elements from TWO lists by position. Result length = length of the SHORTER list.
//    val firstName = listOf("Alex","Sejal","Danny","Max")
//    val lastName = listOf("Smith","jones","brown","potter")

//    val fullName = firstName.zip(lastName){ firstName, lastName ->"$firstName $lastName" }
//    println(fullName)

// Without transform — returns List<Pair<A, B>>
//    println(firstName.zip(lastName))

    // Shorter list determines result size
//    val zipped = listOf(1,2,3).zip(listOf("a","b","c","d"))
//    println(zipped)

    // 43. unzip()
// Splits a List<Pair<A, B>> back into two separate lists. Returns a Pair<List<A>, List<B>>.
//    val (numerical, characters) = zipped.unzip()
//    println(numerical)
//    println(characters)
//
//    val pairs = listOf("Alice" to 90, "Bob" to 85, "Charlie" to 78)
//    val (name, score) = pairs.unzip()
//    println(name)
//    println(score)

    // 44. zipWithNext()
// Zips each element with the NEXT element in the list. Returns a list of size (n - 1). Great for differences/deltas.
//val cumulative = listOf(1,3,6,10,16)
//    val diff = cumulative.zipWithNext{a,b -> b-a}
//    println(diff)

    // Detect increases vs decreases in a price series
//    val price = listOf(100,105,102,108,106,112)
//    val change = price.zipWithNext{prev,curr->
//        when{
//            curr>prev -> "up"
//            curr<prev -> "down"
//            else -> "flat"
//        }
//    }
//    println(change)

    // 45. joinToString()
// Converts a collection to a formatted human-readable String. Fully customizable: separator, prefix, postfix, limit, truncated.

//    val charList = listOf("a", "b", "c", "d", "e", "f")
//    println(charList)
//    println(charList.joinToString (", "))
//
//    println(charList.joinToString(
//        separator = "|",
//        prefix = "{",
//        postfix = "]"
//    ))

    //with element transform
//    println(listOf(1,2,3).joinToString { "item_$it" })
//
//    println((3..100).joinToString(limit =5, truncated = "..."))

    // 46. forEach()
// Iterates over every element performing a side effect. Returns Unit — use when you DON'T need a result.
// You can use forEach with arrays, Lists, Sets, and on a Map’s entries, keys and values properties.

//    listOf("kotlin","java","android").forEach {data->
//        println(data)
//    }
//
//    mapOf("a" to 1, "b" to 2, "c" to 3).forEach { (key, value) ->
//        println("$key -> $value")
//    }
//
//    grocery.forEach {
//        println(it.name)
//    }

    // 47. forEachIndexed()
// Like forEach() but also provides the element's index.
//    listOf("Mon","Tue","Wed","Thu","Fri","Sat","Sun").forEachIndexed { index, string ->
//        println("Day ${index+1} : $string")
//    }

    // 48. onEach()
// Like also() for collections — runs a side effect on each element then returns the ORIGINAL COLLECTION for further chaining.
// Perfect for logging mid-chain without breaking the chain.

//    val pipeline =listOf(1,2,3,1,4,5,9).onEach { println("Raw: $it") }
//        .filter{it>3}.onEach{ println("filtered: $it") }.map{it*10}
//    println(pipeline)

    // 49. find() / findLast()
    // find()     — returns the FIRST element matching the predicate, or null
    // findLast() — returns the LAST  element matching the predicate, or null

//    val searchList = listOf(1, 5, 3, 8, 2, 9, 4)
//
//    println(searchList.find{it>4})
//    println(searchList.find{it>14})
//    println(searchList.findLast{it>4})
//    println(searchList.findLast{it>14})

    // 50. first() / last() with predicate
// Like find() / findLast() but THROWS NoSuchElementException if no match is found. Use firstOrNull / lastOrNull for safety.

//    val safeList = listOf(1, 2, 3, 4, 5)
//    println(safeList.first{it>3})
//    println(safeList.firstOrNull{it>13})
//
//    println(safeList.last{it<4})
//    println(safeList.lastOrNull{it>14})

    // 51. indexOf() / indexOfFirst() / indexOfLast()
// Find the POSITION of an element or first/last predicate match. Returns -1 if not found.

//    val indexList = listOf(10, 20, 30, 20, 10, 30)
//
//    println(indexList.indexOf(20))
//    println(indexList.lastIndexOf(20))
//
//    println(indexList.indexOfFirst { it>15 })
//    println(indexList.indexOfLast { it>15 })
//    println(indexList.indexOf(200))

    // 52. asSequence()
// Converts a collection to a LAZY Sequence.Operations are only computed when the terminal result is needed.
// Critical for performance with large data + long chains.
// Eager (List):     creates a full intermediate list after each step
// Lazy (Sequence):  processes one element at a time, end-to-end

    // Without sequence: filter creates 500k list, map creates 500k list, take takes 5
// With sequence: only processes elements until 5 results are found

//    val lazyResult = (1..1_000_000)
//        .asSequence()
//        .filter{it%2==0}
//        .map{it*it}
//        .take(5)
//        .toList()
//
//    println(lazyResult)

    // String processing with sequence
//    val words2 = "the quick brown fox jumps over the lazy dog".split(" ")
//    val longWords = words2.asSequence()
//        .filter { it.length > 3 }
//        .map { it.uppercase() }
//        .sorted()
//        .toList()
//    println(longWords)

    // 53. generateSequence()
// Creates an INFINITE lazy sequence from a seed and a step function. The sequence ends when the step function returns null.

    // Fibonacci numbers
//    val fibonacci = generateSequence(0 to 1){(a,b) -> b to a+b}
//        .map{(a,_)->a}
//        .take(10)
//        .toList()
//    println(fibonacci)
//
//    val powersOf2 = generateSequence (1){it*2 }
//        .take(8).toList()
//    println(powersOf2)

    // Finite sequence — ends when next value would be null
//    val countdown = generateSequence(10) { if (it > 0) it - 1 else null }.toList()
//    println(countdown)

    // 54. sequence { } builder + yield / yieldAll
    // Builds a lazy sequence imperatively using coroutine-like syntax.
    // yield()    — emits a single value
    // yieldAll() — emits all values from an iterable

//    val evenSequence =sequence{
//        var n =0
//        while(true){
//            yield(n)
//            n+=2
//        }
//    }
//    println(evenSequence.take(17).toList())
//
//    // Mix yield and yieldAll
//    val combined = sequence {
//        yield(0)
//        yieldAll(listOf(1, 2, 3))
//        yieldAll(generateSequence(4) { if (it < 7) it + 1 else null })
//    }
//    println(combined.toList())

    //Useful things

// 1. plus (+) / minus (-) operators
// Create new collections by adding or removing elements. The originals are NEVER modified.

//    val base = listOf(1,2,3)
//    println(base+4)
//    println(base+listOf(4,5))
//    println(base-2)
//    println(base-listOf(1,3))

    // 2. intersect
// Set intersection — elements present in BOTH collections. Returns a Set (no duplicates).

//    val devSkills   = setOf("Kotlin", "Java", "SQL", "Git")
//    val jobRequired = setOf("Kotlin", "Swift", "SQL", "Docker")
//
//    val matching = devSkills intersect jobRequired
//    println(matching)
//
//    println(setOf(1,2,3) intersect setOf(2,3,4))

    // 3. union
// Set union — ALL unique elements from BOTH collections.

//    println(setOf(1, 2, 3) union setOf(3, 4, 5))
//
//    val allSkills = devSkills union jobRequired
//    println(allSkills)

    // 4. subtract
// Set difference — elements in FIRST but NOT in second.

//    val missingSkills = jobRequired subtract devSkills
//    println(missingSkills)
//
//    println(setOf(1, 2, 3, 4) subtract setOf(3, 4))

    //lambda can access its closure
//a closure is a function that can access and, also modify variables from its outer scope, even after that outer scope //has finished executing
    var itemNames = ""
    grocery.forEach{itemNames+= it.name }

    println(itemNames)

    //chain function calls together
    val newPrice = grocery.filter{it.unitPrice>100.0}.map{it.unitPrice-50}
    println(newPrice)
}

