package org.example.guidedclimbs.ae2

// Handles logging in and out. It is Observable, so the GUI is told when the user changes.
// The data sent to the observers is the logged in user, or null after a logout.
class LoginSystem(private val userDao: UserDao) : Observable<User?> {

    override val observers = mutableListOf<Observer<User?>>()

    var currentUser: User? = null
        private set

    fun login(username: String, password: String): Boolean {
        val foundUser = userDao.findUserByUsername(username)
        if (foundUser != null && foundUser.checkPassword(password)) {
            currentUser = foundUser
            notifyAll(foundUser)
            return true
        }
        return false
    }

    fun logout() {
        currentUser = null
        notifyAll(null)
    }
}
