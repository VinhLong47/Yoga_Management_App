package com.example.yogamanagementappmvvm.ui.view.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.*
import com.example.yogamanagementappmvvm.R
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse

class CourseListAdapter(
    context: Context,
    private val courseList: List<YogaCourse>
) : ArrayAdapter<YogaCourse>(context, 0, courseList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val course = courseList[position]
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.course_item, parent, false)

        // Bind data to views
        view.findViewById<TextView>(R.id.tvYogaType).text = course.type
        view.findViewById<TextView>(R.id.tvTime).text = course.time
        view.findViewById<TextView>(R.id.tvDayOfWeek).text = course.dayOfWeek
        view.findViewById<TextView>(R.id.tvDescription).text = course.description
        view.findViewById<TextView>(R.id.tvPrice).text = "$${String.format("%.2f", course.price)}"

        return view
    }
}