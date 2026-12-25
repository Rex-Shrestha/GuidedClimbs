package org.example.guidedclimbs.ae2

import org.jetbrains.exposed.v1.core.Table

// Singleton pattern: one object for each table in the database

// This table is already in the database provided by the tutor
object Users : Table("users") {
    val id = integer("id").autoIncrement()
    val username = text("username")
    val password = text("password")
    val isStaff = integer("is_staff") // 1 for staff, 0 for tourists
    val name = text("name")
    override val primaryKey = PrimaryKey(id)
}
