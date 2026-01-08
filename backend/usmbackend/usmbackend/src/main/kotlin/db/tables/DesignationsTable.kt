package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.Table

object DesignationsTable : Table("designation") {

    val designationid = varchar("designationid", 50)
    val designationname = varchar("designationname", 100).uniqueIndex()
    val scale = varchar("scale", 50)
    val status = varchar("status", 50)
    override val primaryKey = PrimaryKey(designationid)
}