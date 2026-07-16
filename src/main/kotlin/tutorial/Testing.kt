package tutorial

import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

fun add(a: Int, b: Int): Int {
    return a + b
}

class Calculators {

    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun multiply(a: Int, b: Int): Int {
        return a * b
    }
}

class DiscountCalculator {

    fun calculateDiscount(price: Double): Double {

        return when {
            price >= 5000 -> price * 0.20
            price >= 2000 -> price * 0.10
            else -> 0.0
        }
    }
}

class EmailValidator {

    fun isValid(email: String): Boolean {

        return email.contains("@")
                && email.contains(".")
                && email.length > 5
    }
}

class UserRepository {

    fun getUsers(): List<String> {

        return listOf(
            "Alex",
            "John",
            "David"
        )
    }
}

class NumberService {

    fun sortNumbers(
        numbers: List<Int>
    ): List<Int> {

        return numbers.sorted()
    }
}

class Cart {

    private val items = mutableListOf<String>()

    fun addItem(item: String) {
        items.add(item)
    }

    fun getItems(): List<String> {
        return items
    }
}

fun divide(a: Int, b: Int): Int {
    return a / b
}

data class UserM(
    val id: Int,
    val name: String
)

suspend fun fetchUser(): String {
    delay(1000.milliseconds)
    return "ANW"
}

class ApiService {

    fun getUser(): String {
        return "Server User"
    }
}