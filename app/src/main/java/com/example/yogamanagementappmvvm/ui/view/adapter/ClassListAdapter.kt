package com.example.yogamanagementappmvvm.ui.view.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.example.yogamanagementappmvvm.R
import com.example.yogamanagementappmvvm.data.local.model.YogaClass

class ClassListAdapter (
    private val context: Context,
    private val classList: MutableList<YogaClass>
) : BaseAdapter() {

    override fun getCount(): Int = classList.size

    override fun getItem(position: Int): YogaClass = classList[position]

    override fun getItemId(position: Int): Long = classList[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(
            R.layout.class_item, parent, false
        )

        val yogaClass = classList[position]

        val tvTeacher = view.findViewById<TextView>(R.id.tvTeacherName)
        val tvDate = view.findViewById<TextView>(R.id.tvDate)
        val tvComment = view.findViewById<TextView>(R.id.tvComment)

        tvTeacher.text = yogaClass.teacher
        tvDate.text = yogaClass.date
        tvComment.text = yogaClass.comments

        return view
    }

    fun updateData(newData: List<YogaClass>) {
        classList.clear()
        classList.addAll(newData)
        notifyDataSetChanged()
    }
}

