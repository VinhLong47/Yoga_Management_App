package com.example.yogamanagementappmvvm.data.local.model
import androidx.room.*

// YogaCourse model
@Entity(tableName = "yoga_course")
data class YogaCourse (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dayOfWeek: String,
    val time: String,
    val price: Double,
    val type: String,
    val description: String? = null // Optional
)