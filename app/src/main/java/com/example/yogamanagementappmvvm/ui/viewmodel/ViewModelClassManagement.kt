package com.example.yogamanagementappmvvm.ui.viewmodel

import androidx.lifecycle.*
import com.example.yogamanagementappmvvm.data.local.model.YogaClass
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.example.yogamanagementappmvvm.data.repository.YogaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModelClassManagement @Inject constructor(
    private val repository: YogaRepository
) : ViewModel() {

    // All courses
    val allCourses: LiveData<List<YogaCourse>> = repository.allCourses

    // Selected course ID (used to load classes)
    private val _selectedCourseId = MutableLiveData<Int>()
    val selectedCourseId: LiveData<Int> = _selectedCourseId

    // Selected class for editing
    private val _selectedClass = MutableLiveData<YogaClass?>()
    val selectedClass: LiveData<YogaClass?> = _selectedClass

    // Classes for selected course
    val classesForCourse: LiveData<List<YogaClass>> = _selectedCourseId.switchMap { courseId ->
        repository.getClassesForCourse(courseId)
    }

    // Select a course
    fun onCourseSelected(courseId: String) {
        courseId.toIntOrNull()?.let {
            _selectedCourseId.value = it
        }
    }

    // Select a class to edit
    fun onClassSelected(yogaClass: YogaClass) {
        _selectedClass.value = yogaClass
    }

    fun clearSelectedClass() {
        _selectedClass.value = null
    }

    fun insertClass(yogaClass: YogaClass) = viewModelScope.launch {
        repository.insertClass(yogaClass)
    }

    fun updateClass(yogaClass: YogaClass) = viewModelScope.launch {
        repository.updateClass(yogaClass)
    }

    fun deleteClass(yogaClass: YogaClass) = viewModelScope.launch {
        repository.deleteClass(yogaClass)
    }

    //Search for teacher
    private val _searchQuery = MutableLiveData<String>("")
    val searchQuery: LiveData<String> = _searchQuery

    val searchedClasses: LiveData<List<YogaClass>> = _searchQuery.switchMap { query ->
        if (query.isBlank()) {
            classesForCourse
        } else {
            repository.searchClassesByTeacher(query)
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }
}
