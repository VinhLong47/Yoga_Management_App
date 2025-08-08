package com.example.yogamanagementappmvvm.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.example.yogamanagementappmvvm.data.repository.YogaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModelCourseList @Inject constructor(
    private val repository: YogaRepository) : ViewModel() {

    val allCourses: LiveData<List<YogaCourse>> = repository.allCourses

    fun deleteCourse(course: YogaCourse) = viewModelScope.launch {
        repository.deleteCourse(course)
    }

}