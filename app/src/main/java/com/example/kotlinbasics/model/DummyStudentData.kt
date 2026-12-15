package com.example.kotlinbasics.model

object DummyStudentData {

    fun getStudents(): List<Student> {
        return (1..100).map { id ->
            Student(
                id = id,
                name = "Student $id",
                age = 18 + (id % 8),
                marks = 50 + (id % 51),
                email = "student$id@gmail.com",
                phone = "0300${1000000 + id}"
            )
        }
    }
}
