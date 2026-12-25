package org.example.guidedclimbs.ae2

// Factory pattern: creates the correct type of User depending on the role.
object UserFactory {
    fun getUser(role: String, id: Int, username: String, password: String, name: String): User? {
        return when (role) {
            "tourist" -> Tourist(id, username, password, name)
            "staff" -> Staff(id, username, password, name)
            else -> null
        }
    }
}
