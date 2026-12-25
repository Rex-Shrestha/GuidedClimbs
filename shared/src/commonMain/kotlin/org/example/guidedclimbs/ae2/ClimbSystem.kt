package org.example.guidedclimbs.ae2

// Facade pattern: the GUI uses this class, and does not use the DAOs directly.
// Methods which change data return true if they worked, or false if not.
class ClimbSystem(
    val loginSystem: LoginSystem,
    private val today: String // passed in, so that the tests can choose the date
) {
}
