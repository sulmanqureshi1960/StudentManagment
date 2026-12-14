
package com.example.kotlinbasics.basics

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlinbasics.R
import com.example.kotlinbasics.adapter.StudentAdapter
import com.example.kotlinbasics.databinding.ActivityStudentManagementBinding

class StudentManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentManagementBinding
    private lateinit var studentManager: StudentManager
    private lateinit var studentAdapter: StudentAdapter

    private var selectedFilter = 0
    private var selectedSort = 0

    private val mainHandler = Handler(Looper.getMainLooper())
    private var loadingRunnable: Runnable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityStudentManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Handles system bar insets while preserving the layout's original padding.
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
        studentManager.addDummyStudents()

        studentAdapter = StudentAdapter()

        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = studentAdapter

        setupSpinners()
        setupSearch()

        loadStudentsWithLoader()
    }

    // Configures filter and sorting dropdowns.
    private fun setupSpinners() {

        val filterOptions = resources.getStringArray(R.array.student_filters)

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

        val sortOptions = resources.getStringArray(R.array.student_sorts)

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

    // Observes search input changes and refreshes the student list.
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

    // Displays a loading indicator before updating the student list.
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

    // Applies the selected filter, search query, and sorting order.
    private fun updateStudentList() {

        var result = when (selectedFilter) {

            1 -> studentManager.filterStudentsByMarks(
                minMarks = 80
            )

            2 -> studentManager.filterStudentsByMarks(
                minMarks = 60,
                maxMarks = 79
            )

            3 -> studentManager.filterStudentsByMarks(
                maxMarks = 59
            )

            else -> studentManager.getAllStudents()
        }

        val searchText = binding.etSearch.text.toString().trim()

        if (searchText.isNotEmpty()) {

            result = result.filter { student ->
                student.name.contains(searchText, ignoreCase = true)
            }
        }

        result = when (selectedSort) {

            1 -> result.sortedByDescending { student ->
                student.name.lowercase()
            }

            else -> result.sortedBy { student ->
                student.name.lowercase()
            }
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

    // Removes pending tasks when the Activity is destroyed.
    override fun onDestroy() {

        loadingRunnable?.let {
            mainHandler.removeCallbacks(it)
        }

        super.onDestroy()
    }
}
