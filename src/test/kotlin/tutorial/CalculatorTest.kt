package tutorial

import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class CalculatorTest {
//    @Test
//    fun addNumbers() {
//
//        //AAA Pattern : Arrange, Act, Assert
//
//        //Arrange
//        val a = 5
//        val b = 9
//
//        //Act
//        val result = add(a,b)
//
//        //Assert
//        assertEquals(14, result)
//    }

//    private val calculator = Calculators()
//
//    @Test
//    fun add_shouldReturnCorrectResult() {
//
//        val result = calculator.add(5, 3)
//
//        assertEquals(8, result)
//    }
//
//    @Test
//    fun multiply_shouldReturnCorrectResult() {
//
//        val result = calculator.multiply(4, 5)
//
//        assertEquals(20, result)
//    }

//    private val calculator = DiscountCalculator()
//
//    @Test
//    fun shouldGive20PercentDiscount() {
//
//        val result = calculator.calculateDiscount(6000.0)
//
//        assertEquals(1200.0, result)
//    }
//
//    @Test
//    fun shouldGive10PercentDiscount() {
//
//        val result = calculator.calculateDiscount(3000.0)
//
//        assertEquals(300.0, result)
//    }
//
//    @Test
//    fun shouldGiveNoDiscount() {
//
//        val result = calculator.calculateDiscount(1000.0)
//
//        assertEquals(0.0, result)
//    }

//    private val validator = EmailValidator()
//
//    @Test
//    fun validEmailShouldReturnTrue() {
//
//        assertTrue(
//            validator.isValid("krishna@gmail.com")
//        )
//    }
//
//    @Test
//    fun invalidEmailWithoutAtShouldReturnFalse() {
//
//        assertFalse(
//            validator.isValid("krishnagmail.com")
//        )
//    }
//
//    @Test
//    fun invalidEmailWithoutDotShouldReturnFalse() {
//
//        assertFalse(
//            validator.isValid("krishna@gmailcom")
//        )
//    }

//    private val repository = UserRepository()
//
//    @Test
//    fun shouldReturnThreeUsers() {
//
//        val users = repository.getUsers()
//
//        assertEquals(3, users.size)
//    }
//
//    @Test
//    fun shouldContainAlex() {
//
//        val users = repository.getUsers()
//
////        assertEquals(
////            true,
////            users.contains("Alex")
////        )
//
//        assertTrue(
//            users.contains("Alex")
//        )
//    }


//    @Test
//    fun shouldSortNumbers() {
//
//        val service = NumberService()
//
//        val result = service.sortNumbers(
//            listOf(5, 3, 1, 4, 2)
//        )
//
//        assertEquals(
//            listOf(1, 2, 3, 4, 5),
//            result
//        )
//    }

//    @Test
//    fun shouldAddItemsToCart() {
//
//        val cart = Cart()
//
//        cart.addItem("Laptop")
//        cart.addItem("Mouse")
//
//        assertEquals(
//            2,
//            cart.getItems().size
//        )
//    }

//    @Test
//    fun divideByZero() {
//
//        assertThrows<ArithmeticException> {
//            divide(10, 0)
//        }
//    }

//@ParameterizedTest
//@CsvSource("1,3,4",
//    "5,5,10",
//    "10,10,20")
//fun addTest(a:Int, b:Int, expected:Int) {
//    assertEquals(expected, add(a,b))
//}
//
//    @BeforeEach
//    fun setup(){
//        println("setup()")
//    }
//
//    @AfterEach
//    fun cleanup(){
//        println("cleanup()")
//    }

//    @Test
//    fun userCreation() {
//
//        val user = UserM(1, "ANW")
//
//        assertEquals(1, user.id)
//        assertEquals("ANW", user.name)
//    }

//    @Test
//    fun fetchUserTest() = runTest{
//        val user = fetchUser()
//        assertEquals("ANW", user)
//    }

//    private val calculator = Calculators()
//
//    @Nested
//    inner class AdditionTests {
//
//        @Test
//        fun addPositiveNumbers() {
//
//            assertEquals(
//                10,
//                calculator.add(5, 5)
//            )
//        }
//
//        @Test
//        fun addNegativeNumbers() {
//
//            assertEquals(
//                -10,
//                calculator.add(-5, -5)
//            )
//        }
//    }
//
//    @Nested
//    inner class MultiplicationTests {
//
//        @Test
//        fun multiplyPositiveNumbers() {
//
//            assertEquals(
//                25,
//                calculator.multiply(5, 5)
//            )
//        }
//    }


    @Test
    fun testingServer(){
        val api = mockk<ApiService>()
        every {
            api.getUser()
        }returns "Server User"

        val result = api.getUser()
        assertEquals( "Server User",result)
    }

}