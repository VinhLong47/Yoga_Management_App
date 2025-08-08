package com.example.yogamanagementappmvvm.data.repository

import androidx.lifecycle.LiveData
import com.example.yogamanagementappmvvm.data.local.dao.YogaClassDao
import com.example.yogamanagementappmvvm.data.local.dao.YogaCourseDao
import com.example.yogamanagementappmvvm.data.local.model.YogaClass
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.example.yogamanagementappmvvm.data.remote.FirebaseAppDatabase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class YogaRepository @Inject constructor(
    private val courseDao: YogaCourseDao,
    private val classDao: YogaClassDao,
    private val firebaseDb: FirebaseAppDatabase
) {

    val allCourses: LiveData<List<YogaCourse>> = courseDao.getAllCourses()
    val allClasses: LiveData<List<YogaClass>> = classDao.getAllClasses()

    suspend fun insertCourse(yogaCourse: YogaCourse) {
        val generatedId = courseDao.insert(yogaCourse).toInt()
        val courseWithId = yogaCourse.copy(id = generatedId)
        firebaseDb.uploadCourse(courseWithId) // handle upload to firebase
    }

    suspend fun updateCourse(yogaCourse: YogaCourse) {
        courseDao.update(yogaCourse)
        firebaseDb.updateCourse(yogaCourse)
    }

    suspend fun deleteCourse(yogaCourse: YogaCourse) {
        courseDao.delete(yogaCourse)
        firebaseDb.deleteCourse(yogaCourse.id.toString())
    }

    fun getCourseById(id: Int): LiveData<YogaCourse> = courseDao.getCourseById(id)


    suspend fun insertClass(yogaClass: YogaClass): Long {
        return classDao.insert(yogaClass)
    }

    suspend fun updateClass(yogaClass: YogaClass) {
        classDao.update(yogaClass)
    }

    suspend fun deleteClass(yogaClass: YogaClass) {
        classDao.delete(yogaClass)
    }

    fun getClassesForCourse(courseId: Int): LiveData<List<YogaClass>> =
        classDao.getClassForCourse(courseId)


    fun searchClassesByTeacher(name: String): LiveData<List<YogaClass>> =
        classDao.searchByTeacher("%$name%")

}
