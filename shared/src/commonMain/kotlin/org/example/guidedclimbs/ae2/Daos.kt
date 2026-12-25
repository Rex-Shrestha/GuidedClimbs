package org.example.guidedclimbs.ae2

// DAO interfaces. These do not depend on Exposed.

interface UserDao {
    fun findUserByUsername(username: String): User?
}
