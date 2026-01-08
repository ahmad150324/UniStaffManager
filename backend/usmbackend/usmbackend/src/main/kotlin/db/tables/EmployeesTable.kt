package com.fuuastisb.db.tables

import org.jetbrains.exposed.sql.javatime.date
import org.jetbrains.exposed.sql.Table

object EmployeesTable : Table("employee") {

    val employeeid = varchar("employeeid", 20)
    val employeename = varchar("employeename", 100)
    val fathername = varchar("fathername", 100)
    val gender = varchar("gender", 10)

    val designationid = varchar("designationid", 50).references(DesignationsTable.designationid)

    val designationname = varchar("designationname", 100)

    val departmenttype = varchar("departmenttype", 100)
    val departmentname = varchar("departmentname", 100)

    val domicile = varchar("domicile", 50)
    val cnic = varchar("cnic", 15)

    val dateofbirth = date("dateofbirth").nullable()
    val dateofjoining = date("dateofjoining").nullable()
    val dateofleaving = date("dateofleaving").nullable()
    val retirementdate = date("retirementdate").nullable()

    val qualification = varchar("qualification", 100).nullable()
    val researchpaper = varchar("researchpaper", 200).nullable()
    val experience = varchar("experience", 500).nullable()

    val profileimagepath = varchar("profileimagepath", 255).nullable()

    val mobilenumber = varchar("mobilenumber", 15)
    val address = varchar("address", 255)

    val employeeStatus = varchar("employeestatus", 20)

    val departmentid = long("departmentid").references(DepartmentsTable.departmentId)

    val status = varchar("status", 256).nullable()
    val role = varchar("role", 256)

    override val primaryKey = PrimaryKey(employeeid)
}

