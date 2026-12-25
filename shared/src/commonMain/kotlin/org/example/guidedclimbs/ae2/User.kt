package org.example.guidedclimbs.ae2

// Superclass for everyone who can log in.
// The starter had one User class and checked for the username "admin". Using subclasses
// means we can ask "is this user a Staff member?" instead.
abstract class User(val id: Int, val username: String, private val password: String, val name: String) {

    fun checkPassword(enteredPassword: String) = password == enteredPassword
}

class Tourist(id: Int, username: String, password: String, name: String) : User(id, username, password, name)

class Staff(id: Int, username: String, password: String, name: String) : User(id, username, password, name)
