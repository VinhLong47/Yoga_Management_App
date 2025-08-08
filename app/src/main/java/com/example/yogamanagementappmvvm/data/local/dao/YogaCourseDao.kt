package com.example.yogamanagementappmvvm.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse

@Dao
interface YogaCourseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(course: YogaCourse): Long

    @Update
    suspend fun update(course: YogaCourse)

    @Delete
    suspend fun delete(course: YogaCourse)

    @Query("SELECT * FROM yoga_course WHERE id = :id")
    fun getCourseById(id: Int): LiveData<YogaCourse>

    @Query("SELECT * FROM yoga_course ORDER BY id DESC")
    fun getAllCourses(): LiveData<List<YogaCourse>>
}
