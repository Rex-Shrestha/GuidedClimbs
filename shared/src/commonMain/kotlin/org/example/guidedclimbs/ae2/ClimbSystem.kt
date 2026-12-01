package org.example.guidedclimbs.ae2

import kotlin.io.println

data class MenuOption(val title: String, val action: () -> Unit)

class ClimbSystem {

    var climbLeaders = mutableListOf(
        ClimbLeader("jane","Jane", "jane@example.com", "07111111111"),
        ClimbLeader("tom", "Tom", "tom@example.com", "07222222222"),
        ClimbLeader("alex", "Alex", "alex@example.com", "07333333333")
    )

    var climbs = mutableListOf(
        Climb("Mount Weatherstone", 2820.0, 12.0, Difficulty.MODERATE, "Alex"),
        Climb("Ice Glaze Peak", 3315.0, 15.0, Difficulty.HARD, "Jane" ),
        Climb("Green Mountain", 1220.0, 8.0, Difficulty.EASY, "Tom"),
        Climb("Mount Tharg", 2663.0, 13.0, Difficulty.MODERATE, "Jane")
    )

    var users = mutableListOf(
        User("admin", "admin"),
        User("js277", "binnie"),
        User("ts282", "clyde"),
        User("jb139", "flathead"),
        User("dp061", "cupra")
    )
    var allReviews = mutableListOf<Review>()

    var user: User? = null

    var options = arrayOf(
        // :: followed by a method name allows us to specify a method as a callback
        MenuOption("Login", ::login),
        MenuOption("Search for climbs", ::searchForClimbs),
        MenuOption("Book a climb", ::bookClimb),
        MenuOption("View booked climbs", ::viewBookedClimbs),
        MenuOption("Show all climbs", ::showAllClimbs),
        MenuOption("Review a climb", ::reviewClimb),
        MenuOption("View and approve all unauthorised reviews", ::manageReviews),
        MenuOption("Add a new climb leader", ::addClimbLeader),
        MenuOption("Edit the details of an existing climb leader", ::editClimbLeader),
        MenuOption("Logout", ::logout),
    )

    fun menu(): Int {
        println ("\n================ MENU ================")
        options.forEachIndexed { i, option ->
            println("${i + 1}: ${option.title}")
        }
        println("0: Quit")
        return readln().toIntOrNull() ?: -1
    }

    fun run() {
        var choice = menu()
        while (choice != 0) {
            options[choice - 1].action()
            choice = menu()
        }
    }

    fun searchForClimbs() {
        println("Enter difficulty level: ")
        val diff = readln()
        climbs.filter { it.difficulty.diffString == diff }.forEach { println(it) }
    }

    fun findClimbByName(): Climb? {
        println("Enter climb name:")
        val name = readln()
        // find() takes a lambda which specifies a condition, and returns the first object which
        // matches it, or null otherwise.
        return climbs.find { it.mountainName == name }
    }

    fun bookClimb() {
        if (user != null) {
            val climb = findClimbByName()
            if (climb == null) {
                println("No climb with that ID")
            } else {
                // "!!" is the non-null assertion operator.
                // It asserts that we know in our case that user will NOT be null
                // Even though this code is inside an "if" statement which checks this, it's
                // conceivable that another piece of code could modify "user" at the same time we
                // are processing it here.
                user!!.bookClimb(climb)
            }
        } else {
            println("You must be logged in to book a climb")
        }
    }

    fun viewBookedClimbs() {
        if(user != null) {
            user!!.climbs.forEach {
                println(it)
            }
        } else {
            println("Not logged in")
        }
    }

    fun reviewClimb() {
        if(user != null) {
            val climb = findClimbByName()
            if(climb != null && user!!.climbs.find { it.mountainName == climb.mountainName} != null) {
                println("Enter your review: ")
                val reviewText = readln()
                val review = Review(reviewText, user!!, climb.mountainName)
                allReviews.add(review)
            } else {
                println("Either the climb doesn't exist or you haven't done it")
            }
        } else {
            println("You need to be logged in to review a climb")
        }
    }

    fun showAllClimbs() {
        climbs.forEach {
            println(it)
        }
    }

    fun manageReviews() {
        if(user?.username == "admin") {
            val unapprovedReviews = allReviews.filter { !it.approved }
            unapprovedReviews.forEach { println(it) }
            println("Choose a review ID to approve: ")
            val reviewID = readln().toIntOrNull()
            if (reviewID != null) {
                val review = unapprovedReviews.find { it.id == reviewID }
                if (review != null) {
                    review.approve()
                } else {
                    println("No review with that ID")
                }
            } else {
                println("Review ID should be a positive integer.")
            }
        } else {
            println("Not an admin")
        }
    }

    fun login() {
        println("Enter your username: ")
        val username = readln()
        println("Enter your password: ")
        val password = readln()
        val foundUser = users.find { it.username == username && it.password == password}
        if(foundUser != null) {
            user = foundUser
        } else {
            println("Incorrect login details.")
        }
    }

    fun logout() {
        user = null
    }

    fun addClimbLeader() {
        if(user?.username == "admin") {
            println("Enter climb leader username:")
            val username = readln()
            println("Enter climb leader name:")
            val name = readln()
            println("Enter climb leader email:")
            val email = readln()
            println("Enter climb leader phone:")
            val phone = readln()
            climbLeaders.add(ClimbLeader(username, name, email, phone))
        } else {
            println("Not an admin")
        }
    }

    fun editClimbLeader() {
        if(user?.username == "admin") {
            println("Enter climb leader username:")
            val username = readln()
            val climbLeader = climbLeaders.find { it.username == username }
            if(climbLeader != null) {
                println("Enter new name:")
                val name = readln()
                println("Enter new email:")
                val email = readln()
                println("Enter new phone")
                val phone = readln()
                if (name != "") {
                    climbLeader.name = name
                }
                if (email != "") {
                    climbLeader.email = email
                }
                if (phone != "") {
                    climbLeader.phone = phone
                }
            } else {
                println("No climb leader with that username")
            }
        } else {
            println("Not an admin")
        }
    }
}