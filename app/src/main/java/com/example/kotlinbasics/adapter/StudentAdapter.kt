package com.example.kotlinbasics.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.widget.PopupWindow
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinbasics.R
import com.example.kotlinbasics.databinding.ItemMarksChartBinding
import com.example.kotlinbasics.databinding.ItemStudentBinding
import com.example.kotlinbasics.model.Student
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.ValueFormatter
import kotlin.math.roundToInt


class StudentAdapter(
    private val onEditClick: (Student) -> Unit,
    private val onDeleteClick: (Student) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var students = listOf<Student>()
    private var selectedFilter = 0

    // NEW CODE: Currently open popup ko track karega.
    private var activePopupWindow: PopupWindow? = null

    companion object {
        private const val TYPE_CHART = 0
        private const val TYPE_STUDENT = 1
        private const val CHART_MAXIMUM = 100f

        // NEW CODE: Popup ki fixed width 140dp rakhi hai.
        private const val POPUP_WIDTH_DP = 140
    }

    class ChartViewHolder(
        val binding: ItemMarksChartBinding
    ) : RecyclerView.ViewHolder(binding.root)

    class StudentViewHolder(
        val binding: ItemStudentBinding
    ) : RecyclerView.ViewHolder(binding.root)

    private data class MarksRange(
        val label: String,
        val min: Int,
        val max: Int
    )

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

        val ranges = getMarksRanges()

        val entries = ranges.mapIndexed { index, range ->

            val count = students.count {
                it.marks in range.min..range.max
            }

            BarEntry(
                index.toFloat(),
                if (count > 0) range.max.toFloat() else 0f,
                count
            )
        }

        val labels = ranges.map { it.label }

        val dataSet = BarDataSet(entries, "").apply {
            color = ContextCompat.getColor(context, R.color.black)
            setDrawValues(true)
            valueTextSize = 10f
            valueTextColor = ContextCompat.getColor(context, R.color.black)

            valueFormatter = object : ValueFormatter() {
                override fun getBarLabel(barEntry: BarEntry): String {
                    val count = barEntry.data as? Int ?: 0
                    return if (count > 0) count.toString() else ""
                }
            }
        }

        chart.apply {

            description.isEnabled = false
            legend.isEnabled = false

            setScaleEnabled(false)
            setTouchEnabled(false)
            setPinchZoom(false)
            isDragEnabled = false
            setDoubleTapToZoomEnabled(false)

            setFitBars(true)
            setExtraOffsets(0f, 0f, 15f, 0f)

            setNoDataText(
                context.getString(R.string.no_students_found)
            )

            xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(labels)

                position =
                    com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM

                granularity = 1f
                isGranularityEnabled = true

                setLabelCount(labels.size, false)

                textSize = 9f
                setDrawGridLines(false)
                setAvoidFirstLastClipping(true)
            }

            axisLeft.apply {
                axisMinimum = 0f
                axisMaximum = CHART_MAXIMUM

                granularity = 25f
                isGranularityEnabled = true

                setLabelCount(5, true)
                setDrawGridLines(true)

                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return value.roundToInt().toString()
                    }
                }
            }

            axisRight.isEnabled = false

            data = BarData(dataSet).apply {
                barWidth = 0.7f
            }

            invalidate()
        }
    }

    private fun getMarksRanges(): List<MarksRange> {

        return when (selectedFilter) {

            1 -> listOf(
                MarksRange("80-84", 80, 84),
                MarksRange("85-89", 85, 89),
                MarksRange("90-94", 90, 94),
                MarksRange("95-100", 95, 100)
            )

            2 -> listOf(
                MarksRange("60-64", 60, 64),
                MarksRange("65-69", 65, 69),
                MarksRange("70-74", 70, 74),
                MarksRange("75-79", 75, 79)
            )

            3 -> listOf(
                MarksRange("0-9", 0, 9),
                MarksRange("10-19", 10, 19),
                MarksRange("20-29", 20, 29),
                MarksRange("30-39", 30, 39),
                MarksRange("40-49", 40, 49),
                MarksRange("50-59", 50, 59)
            )

            else -> listOf(
                MarksRange("0-9", 0, 9),
                MarksRange("10-19", 10, 19),
                MarksRange("20-29", 20, 29),
                MarksRange("30-39", 30, 39),
                MarksRange("40-49", 40, 49),
                MarksRange("50-59", 50, 59),
                MarksRange("60-69", 60, 69),
                MarksRange("70-79", 70, 79),
                MarksRange("80-89", 80, 89),
                MarksRange("90-100", 90, 100)
            )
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

        // NEW CODE: Three-dot button click par popup open karega.
        binding.btnStudentMenu.setOnClickListener { anchor ->
            showStudentOptions(anchor, student)
        }
    }

    // NEW CODE: Custom PopupWindow create aur display karega.
    private fun showStudentOptions(
        anchor: View,
        student: Student
    ) {

        // NEW CODE: Pehle se open popup close karega.
        activePopupWindow?.dismiss()

        // NEW CODE: Popup layout inflate karega.
        val popupView = LayoutInflater.from(anchor.context).inflate(
            R.layout.popup_student_options,
            null
        )

        // NEW CODE: DP ko pixels mein convert karega.
        val density = anchor.resources.displayMetrics.density
        val popupWidth = (POPUP_WIDTH_DP * density).toInt()

        // UPDATED CODE: Popup ki width explicitly 140dp set ki.
        val popupWindow = PopupWindow(
            popupView,
            popupWidth,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            true
        )

        // NEW CODE: Outside click par popup dismiss hoga.
        popupWindow.isOutsideTouchable = true
        popupWindow.isFocusable = true

        // NEW CODE: Transparent window background set kiya.
        popupWindow.setBackgroundDrawable(
            ColorDrawable(Color.TRANSPARENT)
        )

        // NEW CODE: Popup elevation set ki.
        popupWindow.elevation = 8f * density

        // NEW CODE: Active popup ka reference save kiya.
        activePopupWindow = popupWindow

        // NEW CODE: Popup dismiss hone par reference clear hoga.
        popupWindow.setOnDismissListener {
            if (activePopupWindow === popupWindow) {
                activePopupWindow = null
            }
        }

        // NEW CODE: Edit click par existing Edit callback chalega.
        popupView.findViewById<View>(R.id.optionEdit)
            .setOnClickListener {
                popupWindow.dismiss()
                onEditClick(student)
            }

        // NEW CODE: Delete click par existing Delete callback chalega.
        popupView.findViewById<View>(R.id.optionDelete)
            .setOnClickListener {
                popupWindow.dismiss()
                onDeleteClick(student)
            }

        // NEW CODE: Popup ko three-dot icon ke neeche show karega.
        popupWindow.showAsDropDown(
            anchor,
            anchor.width - popupWidth,
            0
        )
    }

    override fun getItemCount(): Int {
        return students.size + 1
    }

    fun updateStudents(
        newStudents: List<Student>,
        filter: Int = selectedFilter
    ) {
        students = newStudents
        selectedFilter = filter
        notifyDataSetChanged()
    }
}
