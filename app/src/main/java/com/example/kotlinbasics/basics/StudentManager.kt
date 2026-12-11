
package com.example.kotlinbasics.basics

import com.example.kotlinbasics.model.Student

class StudentManager {

    private val students = mutableListOf<Student>()
    //we are using mutableListOf because we need to add, remove, and update student record
    fun addStudent(student: Student) {
        students.add(student)
    }

    fun addDummyStudents() {
        repeat(100) { index ->

            val student = Student(
                id = index + 1,
                name = "Student ${index + 1}",
                age = 18 + (index % 5),
                marks = 50 + (index % 51)
            )

            addStudent(student)
        }
    }

    //Display Student
    fun displayAllStudents() {
        students.forEach { student ->
            println("ID: ${student.id}")
            println("Name: ${student.name}")
            println("Age: ${student.age}")
            println("Marks: ${student.marks}")
            println("--------------------")
        }
    }

    //Search Student
    fun searchStudent(studentName : String){

        val student = students.find {
            it.name.equals(studentName, ignoreCase = true)
        }
        if (student != null) {
            println("Student Found!")
            println("ID: ${student.id}")
            println("Name: ${student.name}")
            println("Age: ${student.age}")
            println("Marks: ${student.marks}")
        } else {
            println("Student Not Found!")
        }

    }




}
