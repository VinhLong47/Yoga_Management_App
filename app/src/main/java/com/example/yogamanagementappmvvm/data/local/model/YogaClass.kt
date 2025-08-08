package com.example.yogamanagementappmvvm.data.local.model

import androidx.room.*

// A yoga course has many yoga class -> foreign key [courseId]
// https://stackoverflow.com/questions/47511750/how-to-use-foreign-key-in-room-persistence-library
@Entity(
    tableName = "yoga_class",
    foreignKeys = [ForeignKey(entity = YogaCourse::class,
        parentColumns = ["id"],
        childColumns = ["courseId"],
        onDelete = ForeignKey.CASCADE)]
)
data class YogaClass(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val courseId: Int,
    val date: String,
    val teacher: String,
    val comments: String? = null
)
