package com.example.yogamanagementappmvvm.ui.view

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.yogamanagementappmvvm.R
import com.example.yogamanagementappmvvm.ui.viewmodel.ViewModelCreateCourse
import androidx.activity.viewModels
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.example.yogamanagementappmvvm.utils.FormValidation
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ActivityCreateCourse : AppCompatActivity() {

    private val viewModel: ViewModelCreateCourse by viewModels()
    private var courseId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_create_course)

        val dayOfWeek = findViewById<Spinner>(R.id.spCourseDayOfWeek)
        val time = findViewById<Spinner>(R.id.spCourseTime)
        val price = findViewById<EditText>(R.id.etCoursePrice)
        val type = findViewById<Spinner>(R.id.spCourseType)
        val description = findViewById<EditText>(R.id.etDescription)
        val btnSaveCourse = findViewById<Button>(R.id.btnSaveCourse)

        // Check if this is an edit
        courseId = intent.getIntExtra("COURSE_ID", -1).takeIf { it != -1 }

        if (courseId != null) {
            viewModel.getCourse(courseId!!).observe(this) { course ->
                course?.let {
                    FormValidation.setSpinnerSelection(dayOfWeek, it.dayOfWeek)
                    FormValidation.setSpinnerSelection(time, it.time)
                    FormValidation.setSpinnerSelection(type, it.type)
                    price.setText(it.price.toString())
                    description.setText(it.description)
                    btnSaveCourse.text = "Update Course"
                }
            }
        }

        btnSaveCourse.setOnClickListener {
            val error = FormValidation.validateCourseForm(
                dayOfWeek.selectedItem.toString(),
                time.selectedItem.toString(),
                type.selectedItem.toString(),
                price.text.toString(),
                description.text.toString()
            )

            if (error.isNotEmpty()) {
                Toast.makeText(this, error.joinToString("\n"), Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val yogaCourse = YogaCourse(
                id = courseId ?: 0, // id required for update
                dayOfWeek = dayOfWeek.selectedItem.toString(),
                time = time.selectedItem.toString(),
                price = price.text.toString().toDouble(),
                type = type.selectedItem.toString(),
                description = description.text.toString()
            )

            if (courseId != null) {
                viewModel.updateCourse(yogaCourse)
                Toast.makeText(this, "Course updated successfully!", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.insertCourse(yogaCourse)
                Toast.makeText(this, "Course created successfully!", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}

