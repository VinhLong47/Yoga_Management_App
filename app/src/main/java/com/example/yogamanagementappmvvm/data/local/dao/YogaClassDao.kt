package com.example.yogamanagementappmvvm.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.yogamanagementappmvvm.data.local.model.YogaClass

@Dao
interface YogaClassDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(yogaClass: YogaClass): Long

    @Update
    suspend fun update(yogaClass: YogaClass)

    @Delete
    suspend fun delete(yogaClass: YogaClass)

    @Query("SELECT * FROM yoga_class WHERE courseId = :courseId")
    fun getClassForCourse(courseId: Int): LiveData<List<YogaClass>>

    @Query("SELECT * FROM yoga_class WHERE id = :id")
    fun getClassById(id: Int): LiveData<YogaClass>

    @Query("SELECT * FROM yoga_class ORDER BY id DESC")
    fun getAllClasses(): LiveData<List<YogaClass>>

    @Query("SELECT * FROM yoga_class WHERE teacher LIKE :name")
    fun searchByTeacher(name: String): LiveData<List<YogaClass>>

    @Query("SELECT * FROM yoga_class WHERE date LIKE :date")
    fun searchByDate(date: String): LiveData<List<YogaClass>>
}
