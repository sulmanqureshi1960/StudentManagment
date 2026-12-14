package com.example.kotlinbasics.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinbasics.R
import com.example.kotlinbasics.databinding.ItemStudentBinding
import com.example.kotlinbasics.model.Student

class StudentAdapter : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    private var students = listOf<Student>()

    class StudentViewHolder(
        val binding: ItemStudentBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentViewHolder {

        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: StudentViewHolder,
        position: Int
    ) {
        val student = students[position]
        val binding = holder.binding
        val context = binding.root.context

        binding.tvStudentName.text = student.name

        binding.tvStudentId.text =
            context.getString(R.string.student_id, student.id)

        binding.tvStudentAge.text =
            context.getString(R.string.student_age, student.age)

        binding.tvStudentMarks.text =
            context.getString(R.string.student_marks, student.marks)

        binding.tvStudentEmail.text =
            context.getString(
                R.string.student_email,
                student.email ?: context.getString(R.string.not_provided)
            )

        binding.tvStudentPhone.text =
            context.getString(
                R.string.student_phone,
                student.phone ?: context.getString(R.string.not_provided)
            )
    }

    override fun getItemCount(): Int {
        return students.size
    }

    fun updateStudents(newStudents: List<Student>) {
        students = newStudents
        notifyDataSetChanged()
    }
}
