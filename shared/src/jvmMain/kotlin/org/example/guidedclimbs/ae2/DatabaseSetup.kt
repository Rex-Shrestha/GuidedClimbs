package org.example.guidedclimbs.ae2

import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

// Loads the database, and adds the tables and example data if they are not there yet
object DatabaseSetup {

    fun connect(filename: String) {
        Database.connect("jdbc:sqlite:$filename", "org.sqlite.JDBC")
        transaction {
            // create() does nothing if the table already exists
            SchemaUtils.create(Users)

            if (Users.selectAll().toList().isEmpty()) addUsers()
        }
    }

    // The same users as the tutor's database. Used by the tests, which start with no database.
    private fun addUsers() {
        addUser("alex", "alex123", 1, "Alex Admin")
        addUser("barbara", "barbara123", 0, "Barbara Brown")
        addUser("charles", "charles123", 0, "Charles Clark")
    }

    private fun addUser(newUsername: String, newPassword: String, staff: Int, newName: String) {
        Users.insert {
            it[username] = newUsername
            it[password] = newPassword
            it[isStaff] = staff
            it[name] = newName
        }
    }

    // Creates the ClimbSystem and the DAOs it needs
    fun createClimbSystem(today: String): ClimbSystem {
        val loginSystem = LoginSystem(ExposedUserDao())
        return ClimbSystem(loginSystem, today)
    }
}
