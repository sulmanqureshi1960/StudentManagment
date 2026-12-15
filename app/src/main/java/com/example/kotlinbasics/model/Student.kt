package com.example.kotlinbasics.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey
    val id: Int,

    val name: String,

    val age: Int,

    val marks: Int,

    val email: String? = null,

    val phone: String? = null
)
