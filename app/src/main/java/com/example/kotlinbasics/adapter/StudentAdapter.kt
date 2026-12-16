package com.example.kotlinbasics.adapter

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupWindow
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinbasics.R
import com.example.kotlinbasics.databinding.ItemMarksChartBinding
import com.example.kotlinbasics.databinding.ItemStudentBinding
import com.example.kotlinbasics.model.Student
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.ValueFormatter
import kotlin.math.roundToInt

class StudentAdapter(
    private val onEditClick: (Student) -> Unit,
    private val onDeleteClick: (Student) -> Unit,
    private val onSelectionChanged: (List<Student>) -> Unit = {}
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var students = emptyList<Student>()
    private var activePopupWindow: PopupWindow? = null

    private val selectedStudentIds = mutableSetOf<Int>()

    val isSelectionMode: Boolean
        get() = selectedStudentIds.isNotEmpty()

    companion object {
        private const val TYPE_CHART = 0
        private const val TYPE_STUDENT = 1
        private const val TOTAL_MARKS = 1050f
        private const val POPUP_WIDTH_DP = 140
    }

    class ChartViewHolder(
        val binding: ItemMarksChartBinding
    ) : RecyclerView.ViewHolder(binding.root)

    class StudentViewHolder(
        val binding: ItemStudentBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) TYPE_CHART else TYPE_STUDENT
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        val inflater = LayoutInflater.from(parent.context)

        return if (viewType == TYPE_CHART) {
            val binding = ItemMarksChartBinding.inflate(
                inflater,
                parent,
                false
            )
            ChartViewHolder(binding)
        } else {
            val binding = ItemStudentBinding.inflate(
                inflater,
                parent,
                false
            )
            StudentViewHolder(binding)
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is ChartViewHolder -> bindChart(holder)

            is StudentViewHolder -> bindStudent(
                holder,
                students[position - 1]
            )
        }
    }

    private fun bindChart(holder: ChartViewHolder) {

        val context = holder.binding.root.context
        val chart = holder.binding.chartMarks

        val entries = students.mapIndexed { index, student ->
            val percentage = (student.marks / TOTAL_MARKS) * 100f

            BarEntry(
                (index + 1).toFloat(),
                percentage
            )
        }

        val dataSet = BarDataSet(
            entries,
            context.getString(R.string.student_marks)
        ).apply {
            color = ContextCompat.getColor(context, R.color.black)
            setDrawValues(false)
        }

        chart.apply {
            description.isEnabled = false
            legend.isEnabled = false

            setScaleEnabled(false)
            setTouchEnabled(false)
            setPinchZoom(false)
            isDoubleTapToZoomEnabled = false
            setDrawGridBackground(false)

            setNoDataText(
                context.getString(R.string.no_students_found)
            )

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                axisMinimum = 0f

                val totalStudents = students.size.toFloat()
                axisMaximum = totalStudents.coerceAtLeast(1f)

                granularity = if (totalStudents > 0f) {
                    totalStudents / 3f
                } else {
                    1f
                }

                isGranularityEnabled = true
                setLabelCount(4, true)

                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return value.roundToInt().toString()
                    }
                }

                textSize = 10f
                setDrawGridLines(false)
                setAvoidFirstLastClipping(true)
            }

            axisLeft.apply {
                axisMinimum = 0f
                axisMaximum = 100f
                granularity = 50f
                isGranularityEnabled = true
                setLabelCount(3, true)

                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return "${value.toInt()}%"
                    }
                }

                textSize = 10f
                setDrawGridLines(true)
            }

            axisRight.isEnabled = false

            data = BarData(dataSet).apply {
                barWidth = 0.7f
            }

            setFitBars(true)
            invalidate()
        }
    }

    private fun bindStudent(
        holder: StudentViewHolder,
        student: Student
    ) {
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

        // UPDATED: Checkbox ki separate row selection mode mein show hoti hai.
        val isSelected = student.id in selectedStudentIds

        binding.layoutSelection.visibility =
            if (isSelectionMode) View.VISIBLE else View.GONE

        binding.checkStudent.isChecked = isSelected

        // UPDATED: Selection mode mein 3-dot menu hide rahega.
        binding.btnStudentMenu.visibility =
            if (isSelectionMode) View.GONE else View.VISIBLE

        // Existing Edit/Delete popup functionality preserved.
        binding.btnStudentMenu.setOnClickListener { anchor ->
            showStudentOptions(anchor, student)
        }

        // Long press selection mode start karta hai.
        binding.root.setOnLongClickListener {
            if (!isSelectionMode) {
                toggleStudentSelection(student)
            }
            true
        }

        // Selection mode mein card tap se select/deselect hota hai.
        binding.root.setOnClickListener {
            if (isSelectionMode) {
                toggleStudentSelection(student)
            }
        }
    }


    private fun toggleStudentSelection(student: Student) {

        if (student.id in selectedStudentIds) {
            selectedStudentIds.remove(student.id)
        } else {
            selectedStudentIds.add(student.id)
        }

        // UPDATED: Selection change hone par Activity ko update karta hai.
        notifySelectionChanged()

        // UPDATED: Checkbox rows aur student cards refresh karta hai.
        notifyItemRangeChanged(1, students.size)
    }


    private fun notifySelectionChanged() {
        val selectedStudents = students.filter { student ->
            student.id in selectedStudentIds
        }

        onSelectionChanged(selectedStudents)
    }

    fun getSelectedStudents(): List<Student> {
        return students.filter { student ->
            student.id in selectedStudentIds
        }
    }

    fun clearSelection() {
        if (selectedStudentIds.isEmpty()) return

        selectedStudentIds.clear()

        notifySelectionChanged()
        notifyItemRangeChanged(1, students.size)
    }

    fun selectAllStudents() {

        students.forEach { student ->
            selectedStudentIds.add(student.id)
        }

        notifySelectionChanged()
        notifyItemRangeChanged(1, students.size)
    }

    private fun showStudentOptions(
        anchor: View,
        student: Student
    ) {

        activePopupWindow?.dismiss()

        val popupView = LayoutInflater.from(anchor.context).inflate(
            R.layout.popup_student_options,
            null
        )

        val density = anchor.resources.displayMetrics.density
        val popupWidth = (POPUP_WIDTH_DP * density).toInt()

        val popupWindow = PopupWindow(
            popupView,
            popupWidth,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            true
        )

        popupWindow.isOutsideTouchable = true
        popupWindow.isFocusable = true

        popupWindow.setBackgroundDrawable(
            ColorDrawable(Color.TRANSPARENT)
        )

        popupWindow.elevation = 8f * density

        activePopupWindow = popupWindow

        popupWindow.setOnDismissListener {
            if (activePopupWindow === popupWindow) {
                activePopupWindow = null
            }
        }

        popupView.findViewById<View>(R.id.optionEdit)
            .setOnClickListener {
                popupWindow.dismiss()
                onEditClick(student)
            }

        popupView.findViewById<View>(R.id.optionDelete)
            .setOnClickListener {
                popupWindow.dismiss()
                onDeleteClick(student)
            }

        popupWindow.showAsDropDown(
            anchor,
            anchor.width - popupWidth,
            0
        )
    }

    override fun getItemCount(): Int {
        return students.size + 1
    }

    fun updateStudents(newStudents: List<Student>) {

        val oldStudents = students
        val updatedStudents = newStudents.toList()

        val diffCallback = object : DiffUtil.Callback() {

            override fun getOldListSize(): Int {
                return oldStudents.size + 1
            }

            override fun getNewListSize(): Int {
                return updatedStudents.size + 1
            }

            override fun areItemsTheSame(
                oldItemPosition: Int,
                newItemPosition: Int
            ): Boolean {

                if (oldItemPosition == 0 || newItemPosition == 0) {
                    return oldItemPosition == 0 && newItemPosition == 0
                }

                return oldStudents[oldItemPosition - 1].id ==
                        updatedStudents[newItemPosition - 1].id
            }

            override fun areContentsTheSame(
                oldItemPosition: Int,
                newItemPosition: Int
            ): Boolean {

                if (oldItemPosition == 0 && newItemPosition == 0) {
                    return true
                }

                if (oldItemPosition == 0 || newItemPosition == 0) {
                    return false
                }

                return oldStudents[oldItemPosition - 1] ==
                        updatedStudents[newItemPosition - 1]
            }
        }

        val diffResult = DiffUtil.calculateDiff(diffCallback)

        students = updatedStudents

        // Filtered list mein mojood na hone wale IDs remove hote hain.
        selectedStudentIds.retainAll(
            students.map { it.id }.toSet()
        )

        diffResult.dispatchUpdatesTo(this)

        notifyItemChanged(0)
        notifyItemRangeChanged(1, students.size)

        notifySelectionChanged()
    }
}
