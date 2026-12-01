package org.example.guidedclimbs.ae2

class ClimbLeader(val username: String, var name: String, var email: String, var phone: String) {
    override fun toString() = "$name ($email, $phone)"
}
