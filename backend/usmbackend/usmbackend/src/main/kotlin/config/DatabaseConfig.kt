package com.fuuastisb.config

import com.fuuastisb.db.tables.UsersTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

fun connectDatabase() {
    Database.connect(
        url = "jdbc:postgresql://localhost:5432/USM",
        driver = "org.postgresql.Driver",
        user = "postgres",
        password = "Abc#123"
    )

    transaction {
        SchemaUtils.create(UsersTable)
    }
}
