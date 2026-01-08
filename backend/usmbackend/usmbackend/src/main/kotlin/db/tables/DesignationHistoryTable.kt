package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.date

object DesignationHistoryTable : Table("employeedesignationhistory") {
    val id = integer("id").autoIncrement()
    val employeeid = varchar("employeeid", 20).references(EmployeesTable.employeeid)
    val designationid = varchar("designationid", 50).references(DesignationsTable.designationid)
    val scale = varchar("scale", 50)
    val promotiondate = date("promotiondate")
    val iscurrent = bool("iscurrent").default(false)

    override val primaryKey = PrimaryKey(id)
}