package com.example.yogamanagementappmvvm.ui.view

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.yogamanagementappmvvm.R
import com.example.yogamanagementappmvvm.data.local.model.YogaClass
import com.example.yogamanagementappmvvm.ui.view.adapter.ClassListAdapter
import com.example.yogamanagementappmvvm.ui.viewmodel.ViewModelClassManagement
import androidx.core.widget.addTextChangedListener
import dagger.hilt.android.AndroidEntryPoint
import java.util.*

@AndroidEntryPoint
class ActivityClassManagement : AppCompatActivity() {

    private val viewModel: ViewModelClassManagement by viewModels()

    private lateinit var spinnerCourses: Spinner
    private lateinit var etDate: EditText
    private lateinit var etTeacher: EditText
    private lateinit var etComments: EditText
    private lateinit var btnSave: Button
    private lateinit var listView: ListView
    private lateinit var classAdapter: ClassListAdapter

    private var courseNames = listOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_class_management)

        spinnerCourses = findViewById(R.id.spinnerCourses)
        etDate = findViewById(R.id.etDate)
        etTeacher = findViewById(R.id.etTeacher)
        etComments = findViewById(R.id.etComments)
        btnSave = findViewById(R.id.btnSaveClass)
        listView = findViewById(R.id.lvClass)
        val etSearchTeacher = findViewById<EditText>(R.id.etSearchTeacher)
        classAdapter = ClassListAdapter(this, mutableListOf())
        listView.adapter = classAdapter

        setupDatePicker()
        observeViewModel()
        setupListeners()

        etSearchTeacher.addTextChangedListener { text ->
            viewModel.onSearchQueryChanged(text?.toString().orEmpty())
        }

        viewModel.searchedClasses.observe(this) { filteredList ->
            classAdapter.updateData(filteredList)
        }
    }

    private fun observeViewModel() {
        // Courses
        viewModel.allCourses.observe(this) { courses ->
            courseNames = courses.map { it.type }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, courseNames)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCourses.adapter = adapter
            if (courses.isNotEmpty()) { // Select first course by default
                spinnerCourses.setSelection(0)
                viewModel.onCourseSelected(courses[0].id.toString())
            }
            // On selection change
            spinnerCourses.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                    val selectedId = courses[position].id
                    viewModel.onCourseSelected(selectedId.toString())
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }

        }

        // Classes for selected course
        viewModel.classesForCourse.observe(this) { classes ->
            classAdapter.updateData(classes)
        }

        // Selected class (to edit)
        viewModel.selectedClass.observe(this) { yogaClass ->
            if (yogaClass != null) {
                etDate.setText(yogaClass.date)
                etTeacher.setText(yogaClass.teacher)
                etComments.setText(yogaClass.comments)
                btnSave.text = "Update Class"
            } else {
                clearForm()
            }
        }
    }

    private fun setupDatePicker() {
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val dateStr = String.format("%02d/%02d/%04d", day, month + 1, year)
                    etDate.setText(dateStr)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupListeners() {
        // Save or update class
        btnSave.setOnClickListener {
            val date = etDate.text.toString().trim()
            val teacher = etTeacher.text.toString().trim()
            val comments = etComments.text.toString().trim()

            if (date.isEmpty() || teacher.isEmpty()) {
                Toast.makeText(this, "Date and teacher name are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedCourseId = viewModel.selectedCourseId.value
            if (selectedCourseId == null) {
                Toast.makeText(this, "No course selected", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val currentClass = viewModel.selectedClass.value
            val yogaClass = currentClass?.copy(
                courseId = selectedCourseId,
                date = date,
                teacher = teacher,
                comments = comments
            ) ?: YogaClass(
                courseId = selectedCourseId,
                date = date,
                teacher = teacher,
                comments = comments
            )

            if (currentClass != null) {
                viewModel.updateClass(yogaClass)
                Toast.makeText(this, "Class updated", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.insertClass(yogaClass)
                Toast.makeText(this, "Class saved", Toast.LENGTH_SHORT).show()
            }

            viewModel.clearSelectedClass()
        }

        // On item click -> Edit
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedClass = classAdapter.getItem(position)
            viewModel.onClassSelected(selectedClass as YogaClass)
        }

        // On long click -> Delete
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val selectedClass = classAdapter.getItem(position)
            AlertDialog.Builder(this)
                .setTitle("Delete Class")
                .setMessage("Are you sure you want to delete this class?")
                .setPositiveButton("Yes") { _, _ ->
                    viewModel.deleteClass(selectedClass as YogaClass)
                    viewModel.clearSelectedClass()
                    Toast.makeText(this, "Class deleted", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
            true
        }
    }



    private fun clearForm() {
        etDate.text.clear()
        etTeacher.text.clear()
        etComments.text.clear()
        btnSave.text = "Save Class"
    }
}
