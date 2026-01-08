package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime
import java.time.LocalDateTime

object UsersTable : Table("users") {
    val id = integer("id").autoIncrement()
    val email = varchar("email", 255).uniqueIndex()
    val password = varchar("password", 255)
    val role = varchar("role", 50)
    val employeeid = varchar("employeeid", 20).references(EmployeesTable.employeeid).nullable()
    val status = varchar("status", 20).default("Active")
    val isfirstlogin = bool("isfirstlogin")
    val createdat = datetime("createdat").default(LocalDateTime.now())

    override val primaryKey = PrimaryKey(id)
}
