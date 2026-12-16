package com.example.kotlinbasics.repository

import com.example.kotlinbasics.local.StudentDao
import com.example.kotlinbasics.model.Student

class StudentRepository(private val studentDao: StudentDao) {

    suspend fun insertDummyStudentsIfEmpty(students: List<Student>) {
        val studentCount = studentDao.getStudentCount()

        if (studentCount == 0) {
            studentDao.insertStudents(students)
        }
    }

    suspend fun insertStudent(student: Student) {
        studentDao.insertStudent(student)
    }

    suspend fun insertStudents(students: List<Student>) {
        studentDao.insertStudents(students)
    }

    suspend fun getAllStudents(): List<Student> {
        return studentDao.getAllStudents()
    }

    suspend fun getStudentCount(): Int {
        return studentDao.getStudentCount()
    }

    suspend fun updateStudent(student: Student) {
        studentDao.updateStudent(student)
    }

    suspend fun deleteStudent(student: Student) {
        studentDao.deleteStudent(student)
    }

    // UPDATED: Selected students ki list DAO ko bhejta hai.
    suspend fun deleteStudents(students: List<Student>) {
        studentDao.deleteStudents(students)
    }
}
