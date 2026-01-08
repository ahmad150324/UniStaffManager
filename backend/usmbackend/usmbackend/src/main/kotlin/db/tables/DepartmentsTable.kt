package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.Op
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime

object DepartmentsTable : Table("department") {

    val departmentId = long("departmentid").autoIncrement()
    val departmentType = varchar("departmenttype", 100)
    val departmentName = varchar("departmentname", 100).uniqueIndex()
    val status = varchar("status", 20).default("Active")
    val createdAt = datetime("created_at")

    override val primaryKey = PrimaryKey(departmentId)
}
