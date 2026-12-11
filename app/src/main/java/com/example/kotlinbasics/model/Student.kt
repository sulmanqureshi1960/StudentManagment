package com.example.kotlinbasics.model

data class Student(
    val id: Int,
    val name: String,
    val age: Int,
    val marks: Int,
    val email: String? = null,
    val phone: String? = null
)