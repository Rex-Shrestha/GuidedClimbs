package org.example.guidedclimbs.ae2
class Review(var text: String, val user: User, val mountainName: String) {

    // Companion objects are shared by all instances of the class
    // We use a companion object to allocate an auto-incrementing ID to each review
    companion object {
        var nextReviewId = 1
    }

    val id = nextReviewId++

    var approved = false
    override fun toString() = "ID $id: $text\nMade by ${user.username}\nFor climb: $mountainName}"
    fun approve() { approved = true }
}
