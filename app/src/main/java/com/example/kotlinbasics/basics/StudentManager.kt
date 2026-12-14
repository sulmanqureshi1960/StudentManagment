
package com.example.kotlinbasics.basics

import com.example.kotlinbasics.model.Student

class StudentManager {

    private val students = mutableListOf<Student>()

    // Sample student names used to generate 100 dummy records.
    private val studentNames = listOf(
        "Ahmed Ali",
        "Ali Hassan",
        "Ahsan Ahmed",
        "Aisha Khan",
        "Amna Tariq",
        "Anas Malik",
        "Asad Iqbal",
        "Bilal Ahmed",
        "Danish Ali",
        "Eman Fatima",
        "Fahad Khan",
        "Farhan Ahmed",
        "Fatima Noor",
        "Hammad Ali",
        "Hamza Tariq",
        "Hassan Raza",
        "Hira Ahmed",
        "Huzaifa Malik",
        "Ibrahim Khan",
        "Imran Ali",
        "Javeria Noor",
        "Kashif Ahmed",
        "Laiba Khan",
        "Mahad Ali",
        "Mahnoor Fatima",
        "Mariam Ahmed",
        "Mehwish Khan",
        "Mubashir Ali",
        "Muhammad Ahmed",
        "Mustafa Hassan",
        "Nadia Tariq",
        "Noman Ali",
        "Omar Farooq",
        "Osama Khan",
        "Qasim Ahmed",
        "Rabia Noor",
        "Rafay Ali",
        "Rameez Khan",
        "Rehan Ahmed",
        "Rida Fatima",
        "Saad Hassan",
        "Saba Tariq",
        "Sahil Ahmed",
        "Salman Ali",
        "Sameer Khan",
        "Sara Ahmed",
        "Shahzaib Ali",
        "Shoaib Ahmed",
        "Sufyan Malik",
        "Taha Hassan",
        "Talha Ahmed",
        "Umar Farooq",
        "Usman Ali",
        "Waleed Khan",
        "Yasir Ahmed",
        "Zain Ali",
        "Zara Khan",
        "Abdullah Ahmed",
        "Areeba Noor",
        "Arham Malik",
        "Aqib Hassan",
        "Bisma Tariq",
        "Dua Fatima",
        "Ehtisham Ali",
        "Faizan Ahmed",
        "Fiza Khan",
        "Ghulam Mustafa",
        "Hafsa Noor",
        "Haris Ali",
        "Irfan Ahmed",
        "Junaid Khan",
        "Khadija Noor",
        "Komal Fatima",
        "Muneeb Ahmed",
        "Nashit Ali",
        "Nimra Khan",
        "Parsa Noor",
        "Rayan Ahmed",
        "Rizwan Ali",
        "Sana Khan",
        "Shayan Ahmed",
        "Taimoor Ali",
        "Uzair Hassan",
        "Wahaj Malik",
        "Yumna Fatima",
        "Zubair Ahmed",
        "Adeel Khan",
        "Aqsa Noor",
        "Babar Ali",
        "Dawood Ahmed",
        "Ehsan Malik",
        "Faisal Khan",
        "Haseeb Ahmed",
        "Jibran Ali",
        "Kamil Hassan",
        "Muzammil Khan",
        "Nabeel Ahmed",
        "Rashid Ali",
        "Shahmeer Khan",
        "Zeeshan Ahmed"
    )

    // Adds a new student to the collection.
    fun addStudent(student: Student) {
        students.add(student)
    }

    // Returns all registered students.
    fun getAllStudents(): List<Student> {
        return students
    }

    // Filters students using optional minimum and maximum marks.
    fun filterStudentsByMarks(
        minMarks: Int? = null,
        maxMarks: Int? = null
    ): List<Student> {

        return students.filter { student ->
            (minMarks == null || student.marks >= minMarks) &&
                    (maxMarks == null || student.marks <= maxMarks)
        }
    }

    // Generates 100 dummy students for testing.
    fun addDummyStudents() {

        students.clear()

        studentNames.forEachIndexed { index, name ->

            val student = Student(
                id = index + 1,
                name = name,
                age = 18 + (index % 5),
                marks = 50 + (index % 51)
            )

            addStudent(student)
        }
    }

    // Prints the details of all students.
    fun displayAllStudents() {
        students.forEach { student ->
            println("ID: ${student.id}")
            println("Name: ${student.name}")
            println("Age: ${student.age}")
            println("Marks: ${student.marks}")
        }
    }

    // Searches for a student by name, ignoring uppercase and lowercase differences.
    fun searchStudent(studentName: String) {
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
