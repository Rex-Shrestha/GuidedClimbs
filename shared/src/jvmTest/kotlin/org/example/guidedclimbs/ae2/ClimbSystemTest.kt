package org.example.guidedclimbs.ae2

import java.io.File
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// Each test starts with a new database. "Today" is always 1st January 2027.
class ClimbSystemTest {

    private val filename = "test.db"
    private lateinit var climbSystem: ClimbSystem

    @BeforeTest
    fun setup() {
        File(filename).delete()
        DatabaseSetup.connect(filename)
        climbSystem = DatabaseSetup.createClimbSystem("2027-01-01")
    }

    @AfterTest
    fun tearDown() {
        File(filename).delete()
    }

    private fun loginAsBarbara() = climbSystem.loginSystem.login("barbara", "barbara123")
    private fun loginAsCharles() = climbSystem.loginSystem.login("charles", "charles123")
    private fun loginAsStaff() = climbSystem.loginSystem.login("alex", "alex123")

    // Task a) a tourist can log in
    @Test
    fun testTouristLogin() {
        assertTrue(loginAsBarbara())
        assertTrue(climbSystem.loginSystem.currentUser is Tourist)
    }

    // Task a) a staff member can log in
    @Test
    fun testStaffLogin() {
        assertTrue(loginAsStaff())
        assertTrue(climbSystem.loginSystem.currentUser is Staff)
    }

    // Task a) error cases: wrong password, and a user who does not exist
    @Test
    fun testIncorrectLogin() {
        assertFalse(climbSystem.loginSystem.login("barbara", "wrong"))
        assertFalse(climbSystem.loginSystem.login("nobody", "barbara123"))
        assertEquals(null, climbSystem.loginSystem.currentUser)
    }
}
