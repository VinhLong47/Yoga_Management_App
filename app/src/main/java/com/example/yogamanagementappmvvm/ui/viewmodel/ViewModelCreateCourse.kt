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
class ViewModelCreateCourse @Inject constructor(
    private val repository: YogaRepository) : ViewModel() {

    fun insertCourse(course: YogaCourse) = viewModelScope.launch {
        repository.insertCourse(course)
    }

    fun updateCourse(course: YogaCourse) = viewModelScope.launch {
        repository.updateCourse(course)
    }

    fun getCourse(id: Int): LiveData<YogaCourse> = repository.getCourseById(id)
}