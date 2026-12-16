package com.example.kotlinbasics.basics

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlinbasics.R
import com.example.kotlinbasics.adapter.StudentAdapter
import com.example.kotlinbasics.databinding.ActivityStudentManagementBinding
import com.example.kotlinbasics.local.DatabaseProvider
import com.example.kotlinbasics.model.Student
import com.example.kotlinbasics.repository.StudentRepository
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class StudentManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentManagementBinding
    private lateinit var studentManager: StudentManager
    private lateinit var studentAdapter: StudentAdapter
    private lateinit var studentRepository: StudentRepository

    private var allStudents = emptyList<Student>()

    private var selectedFilter = 0
    private var selectedSort = 0

    private val mainHandler = Handler(Looper.getMainLooper())
    private var loadingRunnable: Runnable? = null

    private val addStudentLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                lifecycleScope.launch {

                    allStudents = studentRepository.getAllStudents()

                    updateStudentList()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityStudentManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val initialLeft = binding.root.paddingLeft
        val initialTop = binding.root.paddingTop
        val initialRight = binding.root.paddingRight
        val initialBottom = binding.root.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->

            val systemBars = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                        WindowInsetsCompat.Type.displayCutout()
            )

            view.setPadding(
                initialLeft + systemBars.left,
                initialTop + systemBars.top,
                initialRight + systemBars.right,
                initialBottom + systemBars.bottom
            )

            windowInsets
        }

        studentManager = StudentManager()

        val database = DatabaseProvider.getDatabase(this)
        studentRepository = StudentRepository(database.studentDao())

        // UPDATED: Selection callback Activity ko selected list deta hai.
        studentAdapter = StudentAdapter(
            onEditClick = { student ->

                val intent = Intent(
                    this,
                    AddStudentActivity::class.java
                )

                intent.putExtra("student_id", student.id)

                addStudentLauncher.launch(intent)
            },

            onDeleteClick = { student ->
                showDeleteConfirmation(student)
            },

            onSelectionChanged = { selectedStudents ->
                updateSelectionToolbar(selectedStudents)
            }
        )

        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = studentAdapter

        setupSpinners()
        setupSearch()
        setupAddStudentButton()

        // UPDATED: Selection toolbar ke buttons connect karta hai.
        setupSelectionToolbar()

        loadStudentsFromDatabase()
    }

    private fun setupSpinners() {

        val filterOptions = resources.getStringArray(
            R.array.student_filters
        )

        val filterAdapter = ArrayAdapter(
            this,
            R.layout.item_filter,
            filterOptions
        )

        filterAdapter.setDropDownViewResource(R.layout.item_filter)

        binding.actFilter.setAdapter(filterAdapter)
        binding.actFilter.setText(filterOptions[0], false)

        binding.actFilter.setOnItemClickListener { _, _, position, _ ->

            selectedFilter = position
            loadStudentsWithLoader()
        }

        val sortOptions = resources.getStringArray(
            R.array.student_sorts
        )

        val sortAdapter = ArrayAdapter(
            this,
            R.layout.item_filter,
            sortOptions
        )

        sortAdapter.setDropDownViewResource(R.layout.item_filter)

        binding.actSort.setAdapter(sortAdapter)
        binding.actSort.setText(sortOptions[0], false)

        binding.actSort.setOnItemClickListener { _, _, position, _ ->

            selectedSort = position
            loadStudentsWithLoader()
        }
    }

    private fun setupSearch() {

        binding.etSearch.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    loadStudentsWithLoader()
                }

                override fun afterTextChanged(s: Editable?) {}
            }
        )
    }

    private fun setupAddStudentButton() {

        binding.fabAddStudent.setOnClickListener {

            val intent = Intent(
                this,
                AddStudentActivity::class.java
            )

            addStudentLauncher.launch(intent)
        }
    }

    // UPDATED: Selection toolbar ke actions.

    private fun setupSelectionToolbar() {

        // Select All button.
        binding.btnSelectAll.setOnClickListener {
            studentAdapter.selectAllStudents()
        }

        // Multiple selected students delete.
        binding.btnDeleteSelected.setOnClickListener {

            val selectedStudents = studentAdapter.getSelectedStudents()

            if (selectedStudents.isNotEmpty()) {
                showMultipleDeleteConfirmation(selectedStudents)
            }
        }

        // Selection cancel.
        binding.btnCancelSelection.setOnClickListener {
            studentAdapter.clearSelection()
        }
    }


    // UPDATED: Selected count aur toolbar visibility manage karta hai.

    // UPDATED: Selection toolbar aur hint ki visibility manage karta hai.

    private fun updateSelectionToolbar(selectedStudents: List<Student>) {

        val selectedCount = selectedStudents.size
        val isSelecting = selectedCount > 0

        // UPDATED: Select All toolbar graph ke upar fixed position par show hota hai.
        binding.layoutSelectAll.visibility =
            if (isSelecting) View.VISIBLE else View.GONE

        // UPDATED: Delete aur Cancel students list ke neeche show hote hain.
        binding.layoutSelectionActions.visibility =
            if (isSelecting) View.VISIBLE else View.GONE

        // Selected students ki quantity.
        binding.tvSelectedCount.text =
            getString(R.string.selected_students_count, selectedCount)

        // Selection mode mein Add Student button hide hota hai.
        binding.fabAddStudent.visibility =
            if (isSelecting) View.GONE else View.VISIBLE
    }



    private fun loadStudentsFromDatabase() {

        binding.progressBar.visibility = View.VISIBLE
        binding.rvStudents.visibility = View.GONE
        binding.tvNoStudents.visibility = View.GONE

        lifecycleScope.launch {

            studentRepository.insertDummyStudentsIfEmpty(
                studentManager.getAllStudents()
            )

            allStudents = studentRepository.getAllStudents()

            loadStudentsWithLoader()
        }
    }

    private fun loadStudentsWithLoader() {

        loadingRunnable?.let {
            mainHandler.removeCallbacks(it)
        }

        binding.rvStudents.visibility = View.GONE
        binding.tvNoStudents.visibility = View.GONE
        binding.progressBar.visibility = View.VISIBLE

        val task = Runnable {

            updateStudentList()

            binding.progressBar.visibility = View.GONE

            loadingRunnable = null
        }

        loadingRunnable = task

        mainHandler.postDelayed(task, 400L)
    }

    private fun updateStudentList() {

        var result = when (selectedFilter) {

            1 -> allStudents.filter {
                it.marks >= 840
            }

            2 -> allStudents.filter {
                it.marks in 630..839
            }

            3 -> allStudents.filter {
                it.marks <= 629
            }

            else -> allStudents
        }

        val searchText = binding.etSearch.text.toString().trim()

        if (searchText.isNotEmpty()) {

            result = result.filter { student ->
                student.name.contains(searchText, ignoreCase = true)
            }
        }

        result = when (selectedSort) {

            0 -> result.sortedByDescending { student ->
                student.id
            }

            1 -> result.sortedBy { student ->
                student.name.lowercase()
            }

            2 -> result.sortedByDescending { student ->
                student.name.lowercase()
            }

            else -> result
        }

        studentAdapter.updateStudents(result)

        if (result.isEmpty()) {

            binding.rvStudents.visibility = View.GONE
            binding.tvNoStudents.visibility = View.VISIBLE

        } else {

            binding.rvStudents.visibility = View.VISIBLE
            binding.tvNoStudents.visibility = View.GONE
        }
    }

    private fun showDeleteConfirmation(student: Student) {

        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.delete_student)
            .setMessage(
                getString(
                    R.string.delete_student_confirmation,
                    student.name
                )
            )
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(
                R.string.delete_student,
                DialogInterface.OnClickListener { _, _ ->
                    deleteStudent(student)
                }
            )
            .show()
    }

    private fun deleteStudent(student: Student) {

        lifecycleScope.launch {

            studentRepository.deleteStudent(student)

            allStudents = allStudents.filterNot {
                it.id == student.id
            }

            updateStudentList()
        }
    }

    // UPDATED: Multiple selected students ke liye confirmation.
    private fun showMultipleDeleteConfirmation(
        selectedStudents: List<Student>
    ) {

        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.delete_selected)
            .setMessage(
                getString(
                    R.string.delete_selected_confirmation,
                    selectedStudents.size
                )
            )
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(
                R.string.delete_selected
            ) { _, _ ->
                deleteSelectedStudents(selectedStudents)
            }
            .show()
    }

    // UPDATED: Selected students Room aur local list dono se delete karta hai.
    private fun deleteSelectedStudents(
        selectedStudents: List<Student>
    ) {

        lifecycleScope.launch {

            studentRepository.deleteStudents(selectedStudents)

            val selectedIds = selectedStudents.map { it.id }.toSet()

            allStudents = allStudents.filterNot { student ->
                student.id in selectedIds
            }

            studentAdapter.clearSelection()

            updateStudentList()
        }
    }

    override fun onDestroy() {

        loadingRunnable?.let {
            mainHandler.removeCallbacks(it)
        }

        super.onDestroy()
    }
}
