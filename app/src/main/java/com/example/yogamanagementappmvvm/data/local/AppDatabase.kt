package com.example.yogamanagementappmvvm.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.yogamanagementappmvvm.data.local.dao.YogaClassDao
import com.example.yogamanagementappmvvm.data.local.dao.YogaCourseDao
import com.example.yogamanagementappmvvm.data.local.model.YogaClass
import com.example.yogamanagementappmvvm.data.local.model.YogaCourse

@Database(entities = [YogaCourse::class, YogaClass::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun yogaCourseDao(): YogaCourseDao
    abstract fun yogaClassDao(): YogaClassDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "yoga_app_db.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}