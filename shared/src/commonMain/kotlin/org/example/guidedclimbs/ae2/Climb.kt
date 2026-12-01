package org.example.guidedclimbs.ae2

// enum classes allow us to specify a custom type which will only ever have a limited range of
// constant values.
enum class Difficulty(val diffString: String) {
    EASY("easy"),
    MODERATE("moderate"),
    HARD("hard")
}

class Climb(val mountainName: String, val elevation: Double, val distance: Double, val difficulty: Difficulty, var leader: String) {
    override fun toString() = "$mountainName ($elevation metres), distance ${distance}km, difficulty $difficulty, leader $leader"
}