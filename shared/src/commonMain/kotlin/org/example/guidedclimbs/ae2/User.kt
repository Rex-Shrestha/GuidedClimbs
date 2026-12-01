package org.example.guidedclimbs.ae2

class User(val username: String, var password: String) {
    val climbs = mutableListOf<Climb>()

    fun bookClimb(climb: Climb) {
        climbs.add(climb)
    }
}
