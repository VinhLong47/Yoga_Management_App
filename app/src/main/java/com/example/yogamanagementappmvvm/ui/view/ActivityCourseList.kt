package com.example.yogamanagementappmvvm.ui.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.yogamanagementappmvvm.R
import com.example.yogamanagementappmvvm.ui.viewmodel.ViewModelCourseList
import dagger.hilt.android.AndroidEntryPoint
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.example.yogamanagementappmvvm.ui.view.adapter.CourseListAdapter
import kotlin.collections.get

@AndroidEntryPoint
class ActivityCourseList : AppCompatActivity() {

    private val viewModel: ViewModelCourseList by viewModels()
    private lateinit var adapter: CourseListAdapter
    private lateinit var courseListView: ListView
    private var courseList: MutableList<YogaCourse> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_course_list)

        courseListView = findViewById(R.id.lvCourse)

        adapter = CourseListAdapter(this, courseList)
        courseListView.adapter = adapter

        viewModel.allCourses.observe(this) { courses ->
            courseList.clear()
            courseList.addAll(courses)
            adapter.notifyDataSetChanged()
        }

        val btnAddCourse = findViewById<Button>(R.id.btnAddCourse)
        btnAddCourse.setOnClickListener {
            val intent = Intent(this, ActivityCreateCourse::class.java)
            startActivity(intent)
        }

        val btnViewClassSchedule = findViewById<Button>(R.id.btnViewClass)
        btnViewClassSchedule.setOnClickListener {
            val intent = Intent(this, ActivityClassManagement::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        val lvCourse = findViewById<ListView>(R.id.lvCourse)
        lvCourse.adapter = adapter

        // On long click -> delete course
        lvCourse.setOnItemLongClickListener { _, _, position, _ ->
            AlertDialog.Builder(this)
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this course?")
                .setPositiveButton("Yes") { _, _ ->
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show()
                    viewModel.deleteCourse(courseList[position])
                }
                .setNegativeButton("Cancel", null)
                .show()

            true // Indicates the long click was handled
        }

        // On click -> edit course
        lvCourse.setOnItemClickListener { _, _, position, _ ->
            val selectedCourse = courseList[position]

            val intent = Intent(this, ActivityCreateCourse::class.java).apply {
                putExtra("COURSE_ID", selectedCourse.id)
                putExtra("COURSE_DAY", selectedCourse.dayOfWeek)
                putExtra("COURSE_TIME", selectedCourse.time)
                putExtra("COURSE_PRICE", selectedCourse.price)
                putExtra("COURSE_TYPE", selectedCourse.type)
                putExtra("COURSE_DESCRIPTION", selectedCourse.description)
            }
            startActivity(intent)
        }
    }
}