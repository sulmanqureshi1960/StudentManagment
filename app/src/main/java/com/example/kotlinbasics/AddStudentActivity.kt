
package com.example.kotlinbasics.basics

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.kotlinbasics.R
import com.example.kotlinbasics.databinding.ActivityAddStudentBinding
import com.example.kotlinbasics.local.DatabaseProvider
import com.example.kotlinbasics.model.Student
import com.example.kotlinbasics.repository.StudentRepository
import kotlinx.coroutines.launch

class AddStudentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddStudentBinding
    private lateinit var studentRepository: StudentRepository

    private var editingStudentId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = DatabaseProvider.getDatabase(this)
        studentRepository = StudentRepository(database.studentDao())

        editingStudentId = intent.getIntExtra("student_id", -1)
            .takeIf { it != -1 }

        setupToolbar()

        if (editingStudentId != null) {
            loadStudentForEditing()
        }

        binding.btnSaveStudent.setOnClickListener {
            saveStudent()
        }
    }

    private fun setupToolbar() {
        binding.toolbarAddStudent.setNavigationOnClickListener {
            finish()
        }

        if (editingStudentId != null) {
            binding.toolbarAddStudent.title = getString(R.string.edit_student)
            binding.btnSaveStudent.text = getString(R.string.update_student)
        }
    }

    private fun loadStudentForEditing() {
        lifecycleScope.launch {
            val student = studentRepository.getAllStudents()
                .find { it.id == editingStudentId } ?: return@launch

            binding.etStudentName.setText(student.name)
            binding.etStudentAge.setText(student.age.toString())
            binding.etStudentMarks.setText(student.marks.toString())
            binding.etStudentEmail.setText(student.email.orEmpty())
            binding.etStudentPhone.setText(student.phone.orEmpty())
        }
    }

    private fun saveStudent() {

        val name = binding.etStudentName.text.toString().trim()
        val ageText = binding.etStudentAge.text.toString().trim()
        val marksText = binding.etStudentMarks.text.toString().trim()
        val email = binding.etStudentEmail.text.toString().trim()
        val phone = binding.etStudentPhone.text.toString().trim()

        if (name.isEmpty() || ageText.isEmpty() || marksText.isEmpty()) {
            Toast.makeText(
                this,
                "Please fill required fields",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val age = ageText.toIntOrNull()
        val marks = marksText.toIntOrNull()

        // UPDATED CODE: Maximum marks ab 1050 hain.
        if (age == null || age <= 0 || marks == null || marks !in 0..1050) {
            Toast.makeText(
                this,
                "Please enter valid age and marks (0-1050)",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        lifecycleScope.launch {

            val students = studentRepository.getAllStudents()

            val studentId = editingStudentId
                ?: ((students.maxOfOrNull { it.id } ?: 0) + 1)

            val student = Student(
                id = studentId,
                name = name,
                age = age,
                marks = marks,
                email = email.ifEmpty { null },
                phone = phone.ifEmpty { null }
            )

            if (editingStudentId != null) {
                studentRepository.updateStudent(student)
            } else {
                studentRepository.insertStudent(student)
            }

            setResult(RESULT_OK)

            val message = if (editingStudentId != null) {
                "Student updated successfully"
            } else {
                "Student added successfully"
            }

            Toast.makeText(
                this@AddStudentActivity,
                message,
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}
