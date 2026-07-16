package tutorial

import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class FetchUserTest {
    @Test
    fun fetchUserTest() = runTest{
        val user = fetchUser()
        assertEquals("ANW", user)
    }
}