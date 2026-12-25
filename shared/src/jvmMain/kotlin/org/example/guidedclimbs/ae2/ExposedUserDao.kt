package org.example.guidedclimbs.ae2

import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class ExposedUserDao : UserDao {

    override fun findUserByUsername(username: String): User? {
        var user: User? = null
        transaction {
            val resultRow = Users.selectAll().where { Users.username eq username }.singleOrNull()
            resultRow?.let {
                val role = if (it[Users.isStaff] == 1) "staff" else "tourist"
                user = UserFactory.getUser(role, it[Users.id], it[Users.username], it[Users.password], it[Users.name])
            }
        }
        return user
    }
}
